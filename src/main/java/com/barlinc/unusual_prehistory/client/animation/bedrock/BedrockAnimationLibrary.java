package com.barlinc.unusual_prehistory.client.animation.bedrock;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BedrockAnimationLibrary {
    private final Map<String, Animation> animations;

    private BedrockAnimationLibrary(Map<String, Animation> animations) {
        this.animations = Map.copyOf(animations);
    }

    public static BedrockAnimationLibrary load(ResourceLocation resourceLocation) {
        JsonObject document = readJson(resourceLocation);
        JsonObject definitions = document.getAsJsonObject("animations");
        if (definitions == null) {
            throw new IllegalStateException("No animations object in " + resourceLocation);
        }

        Map<String, Animation> parsed = new HashMap<>();
        for (Map.Entry<String, JsonElement> entry : definitions.entrySet()) {
            parsed.put(entry.getKey(), Animation.parse(entry.getValue().getAsJsonObject()));
        }
        return new BedrockAnimationLibrary(parsed);
    }

    public boolean contains(String animationName) {
        return this.animations.containsKey(animationName);
    }

    public int size() {
        return this.animations.size();
    }

    public List<SoundEventKeyframe> soundEvents(String animationName) {
        Animation animation = this.animations.get(animationName);
        return animation == null ? List.of() : animation.soundEvents;
    }

    public record SoundEventKeyframe(float time, String effect) {
    }

    public void apply(Map<String, ModelPart> bones, String animationName, float timeSeconds, float weight) {
        if (weight <= 0.0001F) {
            return;
        }
        Animation animation = this.animations.get(animationName);
        if (animation == null) {
            return;
        }

        float time = animation.resolveTime(timeSeconds);
        for (Map.Entry<String, Map<ChannelType, VectorChannel>> boneEntry : animation.bones.entrySet()) {
            ModelPart part = bones.get(boneEntry.getKey());
            if (part == null) {
                continue;
            }

            for (Map.Entry<ChannelType, VectorChannel> channelEntry : boneEntry.getValue().entrySet()) {
                float[] value = channelEntry.getValue().evaluate(time);
                switch (channelEntry.getKey()) {
                    case ROTATION -> {
                        part.xRot -= value[0] * Mth.DEG_TO_RAD * weight;
                        part.yRot += value[1] * Mth.DEG_TO_RAD * weight;
                        part.zRot -= value[2] * Mth.DEG_TO_RAD * weight;
                    }
                    case POSITION -> {
                        part.x += value[0] * weight;
                        part.y -= value[1] * weight;
                        part.z += value[2] * weight;
                    }
                    case SCALE -> {
                        part.xScale *= Mth.lerp(weight, 1.0F, value[0]);
                        part.yScale *= Mth.lerp(weight, 1.0F, value[1]);
                        part.zScale *= Mth.lerp(weight, 1.0F, value[2]);
                    }
                }
            }
        }
    }

    private enum ChannelType {
        ROTATION,
        POSITION,
        SCALE;

        static ChannelType parse(String name) {
            return switch (name) {
                case "rotation" -> ROTATION;
                case "position" -> POSITION;
                case "scale" -> SCALE;
                default -> throw new IllegalArgumentException("Unsupported Bedrock animation channel: " + name);
            };
        }
    }

    private enum LoopMode {
        ONCE,
        LOOP,
        HOLD
    }

    private static final class Animation {
        private final float length;
        private final LoopMode loopMode;
        private final Map<String, Map<ChannelType, VectorChannel>> bones;
        private final List<SoundEventKeyframe> soundEvents;

        private Animation(float length, LoopMode loopMode, Map<String, Map<ChannelType, VectorChannel>> bones,
                          List<SoundEventKeyframe> soundEvents) {
            this.length = Math.max(0.001F, length);
            this.loopMode = loopMode;
            this.bones = Map.copyOf(bones);
            this.soundEvents = List.copyOf(soundEvents);
        }

        static Animation parse(JsonObject object) {
            float length = object.has("animation_length") ? object.get("animation_length").getAsFloat() : 0.0F;
            LoopMode loopMode = parseLoopMode(object.get("loop"));
            JsonObject boneObject = object.has("bones") ? object.getAsJsonObject("bones") : new JsonObject();
            Map<String, Map<ChannelType, VectorChannel>> bones = new HashMap<>();
            List<SoundEventKeyframe> soundEvents = new ArrayList<>();
            if (object.has("sound_effects")) {
                JsonObject soundObject = object.getAsJsonObject("sound_effects");
                for (Map.Entry<String, JsonElement> soundEntry : soundObject.entrySet()) {
                    JsonObject sound = soundEntry.getValue().getAsJsonObject();
                    if (sound.has("effect")) {
                        soundEvents.add(new SoundEventKeyframe(
                                Float.parseFloat(soundEntry.getKey()), sound.get("effect").getAsString()));
                    }
                }
            }

            for (Map.Entry<String, JsonElement> boneEntry : boneObject.entrySet()) {
                JsonObject channelsObject = boneEntry.getValue().getAsJsonObject();
                Map<ChannelType, VectorChannel> channels = new HashMap<>();
                for (Map.Entry<String, JsonElement> channelEntry : channelsObject.entrySet()) {
                    ChannelType type = ChannelType.parse(channelEntry.getKey());
                    channels.put(type, VectorChannel.parse(channelEntry.getValue()));
                }
                bones.put(boneEntry.getKey(), Map.copyOf(channels));
            }

            return new Animation(length, loopMode, bones, soundEvents);
        }

        private static LoopMode parseLoopMode(JsonElement element) {
            if (element == null || element.isJsonNull()) {
                return LoopMode.ONCE;
            }
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean()) {
                return element.getAsBoolean() ? LoopMode.LOOP : LoopMode.ONCE;
            }
            String mode = element.getAsString();
            if ("true".equalsIgnoreCase(mode)) return LoopMode.LOOP;
            if ("hold_on_last_frame".equalsIgnoreCase(mode)) return LoopMode.HOLD;
            return LoopMode.ONCE;
        }

        float resolveTime(float timeSeconds) {
            if (this.loopMode == LoopMode.LOOP) {
                float wrapped = timeSeconds % this.length;
                return wrapped < 0.0F ? wrapped + this.length : wrapped;
            }
            return Mth.clamp(timeSeconds, 0.0F, this.length);
        }
    }

    private static final class VectorChannel {
        private final List<Keyframe> keyframes;

        private VectorChannel(List<Keyframe> keyframes) {
            this.keyframes = keyframes;
        }

        static VectorChannel parse(JsonElement channelElement) {
            List<Keyframe> frames = new ArrayList<>();
            if (channelElement.isJsonArray()) {
                JsonArray vector = channelElement.getAsJsonArray();
                if (vector.size() != 3) {
                    throw new IllegalArgumentException("Bedrock animation vectors must have three components");
                }
                frames.add(new Keyframe(0.0F,
                        Expression.compile(vector.get(0)),
                        Expression.compile(vector.get(1)),
                        Expression.compile(vector.get(2)),
                        "linear"));
            } else if (channelElement.isJsonObject()) {
                JsonObject object = channelElement.getAsJsonObject();
                for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
                    float time = Float.parseFloat(entry.getKey());
                    JsonElement valueElement = entry.getValue();
                    String interpolation = "linear";

                    if (valueElement.isJsonObject()) {
                        JsonObject keyframe = valueElement.getAsJsonObject();
                        if (keyframe.has("lerp_mode")) {
                            interpolation = keyframe.get("lerp_mode").getAsString();
                        }
                        if (keyframe.has("post")) {
                            valueElement = keyframe.get("post");
                        } else if (keyframe.has("pre")) {
                            valueElement = keyframe.get("pre");
                        }
                    }

                    JsonArray vector = valueElement.getAsJsonArray();
                    if (vector.size() != 3) {
                        throw new IllegalArgumentException("Bedrock animation keyframes must have three components");
                    }
                    frames.add(new Keyframe(time,
                            Expression.compile(vector.get(0)),
                            Expression.compile(vector.get(1)),
                            Expression.compile(vector.get(2)),
                            interpolation));
                }
            } else {
                throw new IllegalArgumentException("Unsupported Bedrock animation channel data: " + channelElement);
            }

            frames.sort(Comparator.comparingDouble(frame -> frame.time));
            return new VectorChannel(List.copyOf(frames));
        }

        float[] evaluate(float time) {
            if (this.keyframes.isEmpty()) {
                return new float[]{0.0F, 0.0F, 0.0F};
            }
            if (this.keyframes.size() == 1 || time <= this.keyframes.get(0).time) {
                return this.keyframes.get(0).evaluate(time);
            }

            int index = 0;
            while (index < this.keyframes.size() - 2 && time > this.keyframes.get(index + 1).time) {
                index++;
            }

            Keyframe from = this.keyframes.get(index);
            Keyframe to = this.keyframes.get(index + 1);
            float interval = to.time - from.time;
            if (interval <= 0.0F) {
                return to.evaluate(time);
            }
            float t = Mth.clamp((time - from.time) / interval, 0.0F, 1.0F);
            float[] p1 = from.evaluate(time);
            float[] p2 = to.evaluate(time);

            if (!"catmullrom".equalsIgnoreCase(from.interpolation)) {
                return new float[]{
                        Mth.lerp(t, p1[0], p2[0]),
                        Mth.lerp(t, p1[1], p2[1]),
                        Mth.lerp(t, p1[2], p2[2])
                };
            }

            float[] p0 = this.keyframes.get(Math.max(0, index - 1)).evaluate(time);
            float[] p3 = this.keyframes.get(Math.min(this.keyframes.size() - 1, index + 2)).evaluate(time);
            return new float[]{
                    catmullRom(p0[0], p1[0], p2[0], p3[0], t),
                    catmullRom(p0[1], p1[1], p2[1], p3[1], t),
                    catmullRom(p0[2], p1[2], p2[2], p3[2], t)
            };
        }

        private static float catmullRom(float p0, float p1, float p2, float p3, float t) {
            float t2 = t * t;
            float t3 = t2 * t;
            return 0.5F * ((2.0F * p1)
                    + (-p0 + p2) * t
                    + (2.0F * p0 - 5.0F * p1 + 4.0F * p2 - p3) * t2
                    + (-p0 + 3.0F * p1 - 3.0F * p2 + p3) * t3);
        }
    }

    private static final class Keyframe {
        private final float time;
        private final Expression x;
        private final Expression y;
        private final Expression z;
        private final String interpolation;

        private Keyframe(float time, Expression x, Expression y, Expression z, String interpolation) {
            this.time = time;
            this.x = x;
            this.y = y;
            this.z = z;
            this.interpolation = interpolation;
        }

        float[] evaluate(float animationTime) {
            return new float[]{this.x.evaluate(animationTime), this.y.evaluate(animationTime), this.z.evaluate(animationTime)};
        }
    }

    @FunctionalInterface
    private interface Expression {
        float evaluate(float animationTime);

        static Expression compile(JsonElement element) {
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
                float value = element.getAsFloat();
                return ignored -> value;
            }
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) {
                return new ExpressionParser(element.getAsString()).parse();
            }
            throw new IllegalArgumentException("Unsupported Bedrock keyframe expression: " + element);
        }
    }

    @FunctionalInterface
    private interface NumericExpression {
        double evaluate(double animationTime);
    }

    private static final class ExpressionParser {
        private final String source;
        private int index;

        private ExpressionParser(String source) {
            this.source = source;
        }

        Expression parse() {
            NumericExpression expression = parseAdditive();
            skipWhitespace();
            if (this.index != this.source.length()) {
                throw error("Unexpected token");
            }
            return animationTime -> (float) expression.evaluate(animationTime);
        }

        private NumericExpression parseAdditive() {
            NumericExpression left = parseMultiplicative();
            while (true) {
                skipWhitespace();
                if (consume('+')) {
                    NumericExpression right = parseMultiplicative();
                    NumericExpression previous = left;
                    left = time -> previous.evaluate(time) + right.evaluate(time);
                } else if (consume('-')) {
                    NumericExpression right = parseMultiplicative();
                    NumericExpression previous = left;
                    left = time -> previous.evaluate(time) - right.evaluate(time);
                } else {
                    return left;
                }
            }
        }

        private NumericExpression parseMultiplicative() {
            NumericExpression left = parseUnary();
            while (true) {
                skipWhitespace();
                if (consume('*')) {
                    NumericExpression right = parseUnary();
                    NumericExpression previous = left;
                    left = time -> previous.evaluate(time) * right.evaluate(time);
                } else if (consume('/')) {
                    NumericExpression right = parseUnary();
                    NumericExpression previous = left;
                    left = time -> {
                        double divisor = right.evaluate(time);
                        return divisor == 0.0D ? 0.0D : previous.evaluate(time) / divisor;
                    };
                } else {
                    return left;
                }
            }
        }

        private NumericExpression parseUnary() {
            skipWhitespace();
            if (consume('-')) {
                NumericExpression value = parseUnary();
                return time -> -value.evaluate(time);
            }
            if (consume('+')) {
                return parseUnary();
            }
            return parsePrimary();
        }

        private NumericExpression parsePrimary() {
            skipWhitespace();
            if (consume('(')) {
                NumericExpression nested = parseAdditive();
                expect(')');
                return nested;
            }

            if (this.index < this.source.length()
                    && (Character.isDigit(this.source.charAt(this.index)) || this.source.charAt(this.index) == '.')) {
                return parseNumber();
            }

            String identifier = parseIdentifier();
            if (identifier.isEmpty()) {
                throw error("Expected a number, variable or function");
            }

            skipWhitespace();
            if (consume('(')) {
                List<NumericExpression> arguments = new ArrayList<>();
                skipWhitespace();
                if (!consume(')')) {
                    do {
                        arguments.add(parseAdditive());
                        skipWhitespace();
                    } while (consume(','));
                    expect(')');
                }
                return function(identifier, arguments);
            }

            if ("query.anim_time".equals(identifier)) return time -> time;
            if ("math.pi".equals(identifier)) return ignored -> Math.PI;
            throw error("Unsupported variable " + identifier);
        }

        private NumericExpression function(String name, List<NumericExpression> args) {
            return switch (name) {
                case "math.sin" -> {
                    requireArgumentCount(name, args, 1);
                    yield time -> Math.sin(Math.toRadians(args.get(0).evaluate(time)));
                }
                case "math.cos" -> {
                    requireArgumentCount(name, args, 1);
                    yield time -> Math.cos(Math.toRadians(args.get(0).evaluate(time)));
                }
                case "math.abs" -> {
                    requireArgumentCount(name, args, 1);
                    yield time -> Math.abs(args.get(0).evaluate(time));
                }
                case "math.clamp" -> {
                    requireArgumentCount(name, args, 3);
                    yield time -> Mth.clamp((float) args.get(0).evaluate(time),
                            (float) args.get(1).evaluate(time),
                            (float) args.get(2).evaluate(time));
                }
                case "math.min" -> {
                    requireArgumentCount(name, args, 2);
                    yield time -> Math.min(args.get(0).evaluate(time), args.get(1).evaluate(time));
                }
                case "math.max" -> {
                    requireArgumentCount(name, args, 2);
                    yield time -> Math.max(args.get(0).evaluate(time), args.get(1).evaluate(time));
                }
                default -> throw error("Unsupported function " + name);
            };
        }

        private void requireArgumentCount(String name, List<NumericExpression> args, int expected) {
            if (args.size() != expected) {
                throw error(name + " expects " + expected + " arguments");
            }
        }

        private NumericExpression parseNumber() {
            int start = this.index;
            boolean exponent = false;
            while (this.index < this.source.length()) {
                char character = this.source.charAt(this.index);
                if (Character.isDigit(character) || character == '.') {
                    this.index++;
                } else if ((character == 'e' || character == 'E') && !exponent) {
                    exponent = true;
                    this.index++;
                    if (this.index < this.source.length()
                            && (this.source.charAt(this.index) == '+' || this.source.charAt(this.index) == '-')) {
                        this.index++;
                    }
                } else {
                    break;
                }
            }
            double value = Double.parseDouble(this.source.substring(start, this.index));
            return ignored -> value;
        }

        private String parseIdentifier() {
            skipWhitespace();
            int start = this.index;
            while (this.index < this.source.length()) {
                char character = this.source.charAt(this.index);
                if (Character.isLetterOrDigit(character) || character == '_' || character == '.') {
                    this.index++;
                } else {
                    break;
                }
            }
            return this.source.substring(start, this.index);
        }

        private boolean consume(char character) {
            if (this.index < this.source.length() && this.source.charAt(this.index) == character) {
                this.index++;
                return true;
            }
            return false;
        }

        private void expect(char character) {
            skipWhitespace();
            if (!consume(character)) {
                throw error("Expected '" + character + "'");
            }
        }

        private void skipWhitespace() {
            while (this.index < this.source.length() && Character.isWhitespace(this.source.charAt(this.index))) {
                this.index++;
            }
        }

        private IllegalArgumentException error(String message) {
            return new IllegalArgumentException(message + " at character " + this.index
                    + " in Molang expression '" + this.source + "'");
        }
    }

    private static JsonObject readJson(ResourceLocation location) {
        var resource = Minecraft.getInstance().getResourceManager().getResource(location).orElseThrow(
                () -> new IllegalStateException("Missing Bedrock animation resource " + location));
        try (var stream = resource.open();
             var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read Bedrock animation resource " + location, exception);
        }
    }
}
