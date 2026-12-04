package com.barlinc.unusual_prehistory.client.animations.entity.mob.update_1;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public final class VelociraptorAnimations {
    private VelociraptorAnimations() {}

    private static AnimationDefinition pose(float length, String bone, float x, float y, float z, boolean looping) {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(length);
        if (looping) builder.looping();
        return builder.addAnimation(bone, new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0.0F, KeyframeAnimations.degreeVec(0, 0, 0), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(length * 0.5F, KeyframeAnimations.degreeVec(x, y, z), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(length, KeyframeAnimations.degreeVec(0, 0, 0), AnimationChannel.Interpolations.LINEAR)
        )).build();
    }

    private static AnimationDefinition gait(float length, float swing) {
        return AnimationDefinition.Builder.withLength(length).looping()
                .addAnimation("left_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0, KeyframeAnimations.degreeVec(swing, 0, 0), AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(length * 0.5F, KeyframeAnimations.degreeVec(-swing, 0, 0), AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(length, KeyframeAnimations.degreeVec(swing, 0, 0), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("right_leg", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0, KeyframeAnimations.degreeVec(-swing, 0, 0), AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(length * 0.5F, KeyframeAnimations.degreeVec(swing, 0, 0), AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(length, KeyframeAnimations.degreeVec(-swing, 0, 0), AnimationChannel.Interpolations.CATMULLROM)))
                .addAnimation("tail", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                        new Keyframe(0, KeyframeAnimations.degreeVec(0, -5, 0), AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(length * 0.5F, KeyframeAnimations.degreeVec(0, 5, 0), AnimationChannel.Interpolations.CATMULLROM),
                        new Keyframe(length, KeyframeAnimations.degreeVec(0, -5, 0), AnimationChannel.Interpolations.CATMULLROM)))
                .build();
    }

    public static final AnimationDefinition LOOKOUT_1 = pose(3F, "head", -8F, 24F, 8F, false);
    public static final AnimationDefinition LOOKOUT_2 = pose(3F, "head", 10F, -22F, -6F, false);
    public static final AnimationDefinition CHATTER = pose(2.5F, "jaw", 34F, 0, 0, false);
    public static final AnimationDefinition SCRATCH_1 = pose(2F, "left_arm", -48F, 0, -22F, false);
    public static final AnimationDefinition SCRATCH_2 = pose(2F, "right_arm", -48F, 0, 22F, false);
    public static final AnimationDefinition PREEN_1 = pose(3F, "head", 28F, -8F, 0F, false);
    public static final AnimationDefinition PREEN_2 = pose(3F, "head", 30F, 10F, 0F, false);
    public static final AnimationDefinition IDLE = pose(2F, "body", 1.5F, 0, 1.5F, true);
    public static final AnimationDefinition SIT_START = pose(0.8F, "body", 22F, 0, 0, false);
    public static final AnimationDefinition SIT = pose(2F, "body", 18F, 0, 0, true);
    public static final AnimationDefinition SIT_END = pose(0.8F, "body", -18F, 0, 0, false);
    public static final AnimationDefinition SLEEP = pose(2F, "head", 28F, 0, 0, true);
    public static final AnimationDefinition WALK = gait(1F, 32F);
    public static final AnimationDefinition RUN = gait(0.5F, 62F);
    public static final AnimationDefinition SWIM = gait(1F, 46F);
    public static final AnimationDefinition JUMP = pose(0.7F, "body", -22F, 0, 0, false);
    public static final AnimationDefinition POKE_1 = pose(0.5F, "left_arm", -42F, 0, -28F, false);
    public static final AnimationDefinition POKE_2 = pose(0.5F, "right_arm", -42F, 0, 28F, false);
    public static final AnimationDefinition POKE_3 = pose(0.5F, "head", 12F, 22F, 0, false);
    public static final AnimationDefinition BITE = pose(0.75F, "head", 38F, 0, 0, false);
    public static final AnimationDefinition KICK = pose(2F, "right_leg", -76F, 0, 0, false);
}
