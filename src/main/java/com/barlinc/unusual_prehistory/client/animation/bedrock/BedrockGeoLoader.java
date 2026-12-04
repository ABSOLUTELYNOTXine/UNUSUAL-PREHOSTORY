package com.barlinc.unusual_prehistory.client.animation.bedrock;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public final class BedrockGeoLoader {
    private BedrockGeoLoader() {
    }

    public static LayerDefinition createLayer(ResourceLocation resourceLocation) {
        JsonObject document = readJson(resourceLocation);
        JsonArray geometries = document.getAsJsonArray("minecraft:geometry");
        if (geometries == null || geometries.size() == 0) {
            throw new IllegalStateException("No minecraft:geometry array in " + resourceLocation);
        }

        JsonObject geometry = geometries.get(0).getAsJsonObject();
        JsonObject description = geometry.getAsJsonObject("description");
        int textureWidth = description.get("texture_width").getAsInt();
        int textureHeight = description.get("texture_height").getAsInt();

        MeshDefinition mesh = new MeshDefinition();
        Map<String, PartDefinition> parts = new HashMap<>();
        Map<String, float[]> pivots = new HashMap<>();
        JsonArray bones = geometry.getAsJsonArray("bones");

        for (JsonElement element : bones) {
            JsonObject bone = element.getAsJsonObject();
            String name = bone.get("name").getAsString();
            float[] pivot = vector(bone.getAsJsonArray("pivot"), new float[]{0.0F, 0.0F, 0.0F});
            float[] rotation = vector(bone.getAsJsonArray("rotation"), new float[]{0.0F, 0.0F, 0.0F});
            String parentName = bone.has("parent") ? bone.get("parent").getAsString() : null;

            PartDefinition parent;
            float[] parentPivot;
            PartPose pose;
            if ("root".equals(name)) {
                parent = mesh.getRoot();
                parentPivot = new float[]{0.0F, 0.0F, 0.0F};
                pose = PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F,
                        toMinecraftRotationX(rotation[0]),
                        toMinecraftRotationY(rotation[1]),
                        toMinecraftRotationZ(rotation[2]));
            } else {
                parent = parentName == null ? mesh.getRoot() : parts.get(parentName);
                if (parent == null) {
                    throw new IllegalStateException("Missing Bedrock parent '" + parentName + "' for bone '" + name + "' in " + resourceLocation);
                }
                parentPivot = parentName == null ? new float[]{0.0F, 0.0F, 0.0F} : pivots.get(parentName);
                pose = PartPose.offsetAndRotation(
                        pivot[0] - parentPivot[0],
                        -(pivot[1] - parentPivot[1]),
                        pivot[2] - parentPivot[2],
                        toMinecraftRotationX(rotation[0]),
                        toMinecraftRotationY(rotation[1]),
                        toMinecraftRotationZ(rotation[2]));
            }

            CubeListBuilder cubes = CubeListBuilder.create();
            JsonArray cubeArray = bone.has("cubes") ? bone.getAsJsonArray("cubes") : new JsonArray();
            for (int index = 0; index < cubeArray.size(); index++) {
                JsonObject cube = cubeArray.get(index).getAsJsonObject();
                if (!cube.has("rotation")) {
                    cubes = addCube(cubes, cube, pivot);
                }
            }

            PartDefinition part = parent.addOrReplaceChild(name, cubes, pose);
            parts.put(name, part);
            pivots.put(name, pivot);

            for (int index = 0; index < cubeArray.size(); index++) {
                JsonObject cube = cubeArray.get(index).getAsJsonObject();
                if (!cube.has("rotation")) {
                    continue;
                }
                float[] cubePivot = vector(cube.getAsJsonArray("pivot"), pivot);
                float[] cubeRotation = vector(cube.getAsJsonArray("rotation"), new float[]{0.0F, 0.0F, 0.0F});
                CubeListBuilder cubeBuilder = addCube(CubeListBuilder.create(), cube, cubePivot);
                part.addOrReplaceChild(name + "_cube_" + index, cubeBuilder,
                        PartPose.offsetAndRotation(
                                cubePivot[0] - pivot[0],
                                -(cubePivot[1] - pivot[1]),
                                cubePivot[2] - pivot[2],
                                toMinecraftRotationX(cubeRotation[0]),
                                toMinecraftRotationY(cubeRotation[1]),
                                toMinecraftRotationZ(cubeRotation[2])));
            }
        }

        return LayerDefinition.create(mesh, textureWidth, textureHeight);
    }

    public static Map<String, ModelPart> collectBones(ModelPart bakedRoot, ResourceLocation resourceLocation) {
        JsonObject document = readJson(resourceLocation);
        JsonArray geometries = document.getAsJsonArray("minecraft:geometry");
        if (geometries == null || geometries.size() == 0) {
            throw new IllegalStateException("No minecraft:geometry array in " + resourceLocation);
        }

        JsonArray bones = geometries.get(0).getAsJsonObject().getAsJsonArray("bones");
        Map<String, ModelPart> parts = new HashMap<>();
        for (JsonElement element : bones) {
            JsonObject bone = element.getAsJsonObject();
            String name = bone.get("name").getAsString();
            if ("root".equals(name)) {
                parts.put(name, bakedRoot.getChild(name));
                continue;
            }

            String parentName = bone.has("parent") ? bone.get("parent").getAsString() : null;
            ModelPart parent = parentName == null ? bakedRoot : parts.get(parentName);
            if (parent == null) {
                throw new IllegalStateException("Missing baked Bedrock parent '" + parentName
                        + "' for bone '" + name + "' in " + resourceLocation);
            }
            parts.put(name, parent.getChild(name));
        }
        return Map.copyOf(parts);
    }

    private static CubeListBuilder addCube(CubeListBuilder builder, JsonObject cube, float[] pivot) {
        float[] origin = vector(cube.getAsJsonArray("origin"), new float[]{0.0F, 0.0F, 0.0F});
        float[] size = vector(cube.getAsJsonArray("size"), new float[]{0.0F, 0.0F, 0.0F});
        JsonArray uv = cube.getAsJsonArray("uv");
        if (uv == null || uv.size() < 2) {
            throw new IllegalStateException("Bedrock cube is missing a 2D UV origin");
        }

        int u = Math.round(uv.get(0).getAsFloat());
        int v = Math.round(uv.get(1).getAsFloat());
        float inflate = cube.has("inflate") ? cube.get("inflate").getAsFloat() : 0.0F;
        boolean mirror = cube.has("mirror") && cube.get("mirror").getAsBoolean();

        float x = origin[0] - pivot[0];
        float y = pivot[1] - origin[1] - size[1];
        float z = origin[2] - pivot[2];

        builder.texOffs(u, v);
        if (mirror) {
            builder.mirror();
        }
        builder.addBox(x, y, z, size[0], size[1], size[2], new CubeDeformation(inflate));
        if (mirror) {
            builder.mirror(false);
        }
        return builder;
    }

    private static float[] vector(JsonArray array, float[] fallback) {
        if (array == null || array.size() < 3) {
            return fallback;
        }
        return new float[]{
                array.get(0).getAsFloat(),
                array.get(1).getAsFloat(),
                array.get(2).getAsFloat()
        };
    }

    private static float toMinecraftRotationX(float degrees) {
        return -degrees * Mth.DEG_TO_RAD;
    }

    private static float toMinecraftRotationY(float degrees) {
        return degrees * Mth.DEG_TO_RAD;
    }

    private static float toMinecraftRotationZ(float degrees) {
        return -degrees * Mth.DEG_TO_RAD;
    }

    private static JsonObject readJson(ResourceLocation location) {
        var resource = Minecraft.getInstance().getResourceManager().getResource(location).orElseThrow(
                () -> new IllegalStateException("Missing Bedrock geometry resource " + location));
        try (var stream = resource.open();
             var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read Bedrock geometry resource " + location, exception);
        }
    }
}
