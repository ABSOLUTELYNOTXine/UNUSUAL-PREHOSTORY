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
    public static final AnimationDefinition LOOKOUT_1 = createLOOKOUT_1();
    public static final AnimationDefinition LOOKOUT_2 = createLOOKOUT_2();
    public static final AnimationDefinition CHATTER = createCHATTER();
    public static final AnimationDefinition SCRATCH_1 = createSCRATCH_1();
    public static final AnimationDefinition SCRATCH_2 = createSCRATCH_2();
    public static final AnimationDefinition PREEN_1 = createPREEN_1();
    public static final AnimationDefinition PREEN_2 = createPREEN_2();
    public static final AnimationDefinition IDLE = createIDLE();
    public static final AnimationDefinition SIT_START = createSIT_START();
    public static final AnimationDefinition SIT = createSIT();
    public static final AnimationDefinition SIT_END = createSIT_END();
    public static final AnimationDefinition SLEEP = createSLEEP();
    public static final AnimationDefinition WALK = createWALK();
    public static final AnimationDefinition RUN = createRUN();
    public static final AnimationDefinition SWIM = createSWIM();
    public static final AnimationDefinition JUMP = createJUMP();
    public static final AnimationDefinition POKE_1 = createPOKE_1();
    public static final AnimationDefinition POKE_2 = createPOKE_2();
    public static final AnimationDefinition POKE_3 = createPOKE_3();
    public static final AnimationDefinition BITE = createBITE();
    public static final AnimationDefinition KICK = createKICK();

    private static AnimationDefinition createLOOKOUT_1() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3.0F);
        addLOOKOUT_10(builder);
        addLOOKOUT_11(builder);
        addLOOKOUT_12(builder);
        addLOOKOUT_13(builder);
        addLOOKOUT_14(builder);
        addLOOKOUT_15(builder);
        addLOOKOUT_16(builder);
        return builder.build();
    }
    private static AnimationDefinition createLOOKOUT_2() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3.0F);
        addLOOKOUT_20(builder);
        addLOOKOUT_21(builder);
        addLOOKOUT_22(builder);
        addLOOKOUT_23(builder);
        addLOOKOUT_24(builder);
        addLOOKOUT_25(builder);
        addLOOKOUT_26(builder);
        return builder.build();
    }
    private static AnimationDefinition createCHATTER() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(3.0F);
        addCHATTER0(builder);
        addCHATTER1(builder);
        addCHATTER2(builder);
        addCHATTER3(builder);
        addCHATTER4(builder);
        addCHATTER5(builder);
        addCHATTER6(builder);
        addCHATTER7(builder);
        addCHATTER8(builder);
        return builder.build();
    }
    private static AnimationDefinition createSCRATCH_1() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(2.0F);
        addSCRATCH_10(builder);
        addSCRATCH_11(builder);
        addSCRATCH_12(builder);
        addSCRATCH_13(builder);
        addSCRATCH_14(builder);
        addSCRATCH_15(builder);
        addSCRATCH_16(builder);
        addSCRATCH_17(builder);
        addSCRATCH_18(builder);
        addSCRATCH_19(builder);
        return builder.build();
    }
    private static AnimationDefinition createSCRATCH_2() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(2.0F);
        addSCRATCH_20(builder);
        addSCRATCH_21(builder);
        addSCRATCH_22(builder);
        addSCRATCH_23(builder);
        addSCRATCH_24(builder);
        addSCRATCH_25(builder);
        addSCRATCH_26(builder);
        addSCRATCH_27(builder);
        addSCRATCH_28(builder);
        addSCRATCH_29(builder);
        return builder.build();
    }
    private static AnimationDefinition createPREEN_1() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(4.0F);
        addPREEN_10(builder);
        addPREEN_11(builder);
        addPREEN_12(builder);
        addPREEN_13(builder);
        addPREEN_14(builder);
        addPREEN_15(builder);
        addPREEN_16(builder);
        addPREEN_17(builder);
        addPREEN_18(builder);
        addPREEN_19(builder);
        addPREEN_110(builder);
        addPREEN_111(builder);
        addPREEN_112(builder);
        addPREEN_113(builder);
        addPREEN_114(builder);
        addPREEN_115(builder);
        addPREEN_116(builder);
        addPREEN_117(builder);
        addPREEN_118(builder);
        addPREEN_119(builder);
        addPREEN_120(builder);
        addPREEN_121(builder);
        addPREEN_122(builder);
        addPREEN_123(builder);
        addPREEN_124(builder);
        addPREEN_125(builder);
        addPREEN_126(builder);
        addPREEN_127(builder);
        addPREEN_128(builder);
        return builder.build();
    }
    private static AnimationDefinition createPREEN_2() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(4.0F);
        addPREEN_20(builder);
        addPREEN_21(builder);
        addPREEN_22(builder);
        addPREEN_23(builder);
        addPREEN_24(builder);
        addPREEN_25(builder);
        addPREEN_26(builder);
        addPREEN_27(builder);
        addPREEN_28(builder);
        addPREEN_29(builder);
        addPREEN_210(builder);
        addPREEN_211(builder);
        addPREEN_212(builder);
        addPREEN_213(builder);
        addPREEN_214(builder);
        addPREEN_215(builder);
        addPREEN_216(builder);
        addPREEN_217(builder);
        addPREEN_218(builder);
        addPREEN_219(builder);
        addPREEN_220(builder);
        addPREEN_221(builder);
        addPREEN_222(builder);
        addPREEN_223(builder);
        addPREEN_224(builder);
        addPREEN_225(builder);
        addPREEN_226(builder);
        addPREEN_227(builder);
        addPREEN_228(builder);
        return builder.build();
    }
    private static AnimationDefinition createIDLE() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(8.0F);
        builder.looping();
        addIDLE0(builder);
        addIDLE1(builder);
        addIDLE2(builder);
        addIDLE3(builder);
        addIDLE4(builder);
        addIDLE5(builder);
        addIDLE6(builder);
        addIDLE7(builder);
        addIDLE8(builder);
        addIDLE9(builder);
        addIDLE10(builder);
        addIDLE11(builder);
        addIDLE12(builder);
        addIDLE13(builder);
        addIDLE14(builder);
        addIDLE15(builder);
        addIDLE16(builder);
        addIDLE17(builder);
        addIDLE18(builder);
        addIDLE19(builder);
        addIDLE20(builder);
        addIDLE21(builder);
        addIDLE22(builder);
        addIDLE23(builder);
        addIDLE24(builder);
        return builder.build();
    }
    private static AnimationDefinition createSIT_START() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.0F);
        addSIT_START0(builder);
        addSIT_START1(builder);
        addSIT_START2(builder);
        addSIT_START3(builder);
        addSIT_START4(builder);
        addSIT_START5(builder);
        addSIT_START6(builder);
        addSIT_START7(builder);
        addSIT_START8(builder);
        addSIT_START9(builder);
        addSIT_START10(builder);
        addSIT_START11(builder);
        addSIT_START12(builder);
        addSIT_START13(builder);
        addSIT_START14(builder);
        addSIT_START15(builder);
        addSIT_START16(builder);
        addSIT_START17(builder);
        addSIT_START18(builder);
        addSIT_START19(builder);
        addSIT_START20(builder);
        addSIT_START21(builder);
        addSIT_START22(builder);
        addSIT_START23(builder);
        addSIT_START24(builder);
        addSIT_START25(builder);
        addSIT_START26(builder);
        return builder.build();
    }
    private static AnimationDefinition createSIT() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(8.0F);
        builder.looping();
        addSIT0(builder);
        addSIT1(builder);
        addSIT2(builder);
        addSIT3(builder);
        addSIT4(builder);
        addSIT5(builder);
        addSIT6(builder);
        addSIT7(builder);
        addSIT8(builder);
        addSIT9(builder);
        addSIT10(builder);
        addSIT11(builder);
        addSIT12(builder);
        addSIT13(builder);
        addSIT14(builder);
        addSIT15(builder);
        addSIT16(builder);
        addSIT17(builder);
        addSIT18(builder);
        addSIT19(builder);
        addSIT20(builder);
        addSIT21(builder);
        addSIT22(builder);
        addSIT23(builder);
        addSIT24(builder);
        addSIT25(builder);
        addSIT26(builder);
        return builder.build();
    }
    private static AnimationDefinition createSIT_END() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.0F);
        addSIT_END0(builder);
        addSIT_END1(builder);
        addSIT_END2(builder);
        addSIT_END3(builder);
        addSIT_END4(builder);
        addSIT_END5(builder);
        addSIT_END6(builder);
        addSIT_END7(builder);
        addSIT_END8(builder);
        addSIT_END9(builder);
        addSIT_END10(builder);
        addSIT_END11(builder);
        addSIT_END12(builder);
        addSIT_END13(builder);
        addSIT_END14(builder);
        addSIT_END15(builder);
        addSIT_END16(builder);
        addSIT_END17(builder);
        addSIT_END18(builder);
        addSIT_END19(builder);
        addSIT_END20(builder);
        addSIT_END21(builder);
        addSIT_END22(builder);
        addSIT_END23(builder);
        addSIT_END24(builder);
        addSIT_END25(builder);
        addSIT_END26(builder);
        return builder.build();
    }
    private static AnimationDefinition createSLEEP() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(8.0F);
        builder.looping();
        addSLEEP0(builder);
        addSLEEP1(builder);
        addSLEEP2(builder);
        addSLEEP3(builder);
        addSLEEP4(builder);
        addSLEEP5(builder);
        addSLEEP6(builder);
        addSLEEP7(builder);
        addSLEEP8(builder);
        addSLEEP9(builder);
        addSLEEP10(builder);
        addSLEEP11(builder);
        addSLEEP12(builder);
        addSLEEP13(builder);
        addSLEEP14(builder);
        addSLEEP15(builder);
        addSLEEP16(builder);
        addSLEEP17(builder);
        addSLEEP18(builder);
        addSLEEP19(builder);
        addSLEEP20(builder);
        addSLEEP21(builder);
        addSLEEP22(builder);
        addSLEEP23(builder);
        addSLEEP24(builder);
        addSLEEP25(builder);
        addSLEEP26(builder);
        addSLEEP27(builder);
        addSLEEP28(builder);
        return builder.build();
    }
    private static AnimationDefinition createWALK() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(1.0F);
        builder.looping();
        addWALK0(builder);
        addWALK1(builder);
        addWALK2(builder);
        addWALK3(builder);
        addWALK4(builder);
        addWALK5(builder);
        addWALK6(builder);
        addWALK7(builder);
        addWALK8(builder);
        addWALK9(builder);
        addWALK10(builder);
        addWALK11(builder);
        addWALK12(builder);
        addWALK13(builder);
        addWALK14(builder);
        addWALK15(builder);
        addWALK16(builder);
        addWALK17(builder);
        addWALK18(builder);
        addWALK19(builder);
        addWALK20(builder);
        addWALK21(builder);
        addWALK22(builder);
        addWALK23(builder);
        return builder.build();
    }
    private static AnimationDefinition createRUN() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.5F);
        builder.looping();
        addRUN0(builder);
        addRUN1(builder);
        addRUN2(builder);
        addRUN3(builder);
        addRUN4(builder);
        addRUN5(builder);
        addRUN6(builder);
        addRUN7(builder);
        addRUN8(builder);
        addRUN9(builder);
        addRUN10(builder);
        addRUN11(builder);
        addRUN12(builder);
        addRUN13(builder);
        addRUN14(builder);
        addRUN15(builder);
        addRUN16(builder);
        addRUN17(builder);
        addRUN18(builder);
        addRUN19(builder);
        addRUN20(builder);
        addRUN21(builder);
        addRUN22(builder);
        addRUN23(builder);
        return builder.build();
    }
    private static AnimationDefinition createSWIM() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(4.0F);
        builder.looping();
        addSWIM0(builder);
        addSWIM1(builder);
        addSWIM2(builder);
        addSWIM3(builder);
        addSWIM4(builder);
        addSWIM5(builder);
        addSWIM6(builder);
        addSWIM7(builder);
        addSWIM8(builder);
        addSWIM9(builder);
        addSWIM10(builder);
        addSWIM11(builder);
        addSWIM12(builder);
        addSWIM13(builder);
        addSWIM14(builder);
        addSWIM15(builder);
        addSWIM16(builder);
        addSWIM17(builder);
        addSWIM18(builder);
        addSWIM19(builder);
        addSWIM20(builder);
        addSWIM21(builder);
        addSWIM22(builder);
        addSWIM23(builder);
        return builder.build();
    }
    private static AnimationDefinition createJUMP() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(4.0F);
        builder.looping();
        addJUMP0(builder);
        addJUMP1(builder);
        addJUMP2(builder);
        addJUMP3(builder);
        addJUMP4(builder);
        addJUMP5(builder);
        addJUMP6(builder);
        addJUMP7(builder);
        addJUMP8(builder);
        addJUMP9(builder);
        addJUMP10(builder);
        addJUMP11(builder);
        addJUMP12(builder);
        addJUMP13(builder);
        addJUMP14(builder);
        addJUMP15(builder);
        addJUMP16(builder);
        addJUMP17(builder);
        addJUMP18(builder);
        addJUMP19(builder);
        addJUMP20(builder);
        addJUMP21(builder);
        addJUMP22(builder);
        addJUMP23(builder);
        return builder.build();
    }
    private static AnimationDefinition createPOKE_1() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.5F);
        addPOKE_10(builder);
        addPOKE_11(builder);
        addPOKE_12(builder);
        addPOKE_13(builder);
        return builder.build();
    }
    private static AnimationDefinition createPOKE_2() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.5F);
        addPOKE_20(builder);
        addPOKE_21(builder);
        addPOKE_22(builder);
        addPOKE_23(builder);
        return builder.build();
    }
    private static AnimationDefinition createPOKE_3() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.5F);
        addPOKE_30(builder);
        addPOKE_31(builder);
        addPOKE_32(builder);
        addPOKE_33(builder);
        return builder.build();
    }
    private static AnimationDefinition createBITE() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(0.75F);
        addBITE0(builder);
        addBITE1(builder);
        addBITE2(builder);
        addBITE3(builder);
        addBITE4(builder);
        addBITE5(builder);
        addBITE6(builder);
        addBITE7(builder);
        addBITE8(builder);
        addBITE9(builder);
        addBITE10(builder);
        return builder.build();
    }
    private static AnimationDefinition createKICK() {
        AnimationDefinition.Builder builder = AnimationDefinition.Builder.withLength(2.0F);
        addKICK0(builder);
        addKICK1(builder);
        addKICK2(builder);
        addKICK3(builder);
        addKICK4(builder);
        addKICK5(builder);
        addKICK6(builder);
        addKICK7(builder);
        addKICK8(builder);
        addKICK9(builder);
        addKICK10(builder);
        addKICK11(builder);
        addKICK12(builder);
        addKICK13(builder);
        addKICK14(builder);
        addKICK15(builder);
        addKICK16(builder);
        addKICK17(builder);
        addKICK18(builder);
        addKICK19(builder);
        addKICK20(builder);
        addKICK21(builder);
        addKICK22(builder);
        addKICK23(builder);
        addKICK24(builder);
        addKICK25(builder);
        addKICK26(builder);
        addKICK27(builder);
        addKICK28(builder);
        addKICK29(builder);
        addKICK30(builder);
        return builder.build();
    }

    private static void addLOOKOUT_10(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(-20.0F, 20.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(-20.0F, 20.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(30.0F, -20.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(30.0F, -20.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_11(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-10.0F, 20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-10.0F, 20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-30.0F, -20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4167F, KeyframeAnimations.degreeVec(-30.0F, -20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_12(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 40.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_14(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_15(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5417F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.7083F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5417F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7083F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_16(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_20(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(-20.0F, -20.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(-20.0F, -20.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(30.0F, 20.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(30.0F, 20.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_21(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-10.0F, -20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-10.0F, -20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-30.0F, 20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4167F, KeyframeAnimations.degreeVec(-30.0F, 20.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_22(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_23(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 40.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_24(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -30.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_25(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5417F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.7083F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5417F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7083F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addLOOKOUT_26(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.7917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addCHATTER0(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(15.244717418524232F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(17.06107373853763F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5499999999999999F, KeyframeAnimations.degreeVec(22.93892626146236F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6499999999999999F, KeyframeAnimations.degreeVec(24.75528258147577F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7499999999999999F, KeyframeAnimations.degreeVec(20.00000000000001F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8499999999999999F, KeyframeAnimations.degreeVec(15.244717418524235F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9499999999999998F, KeyframeAnimations.degreeVec(17.061073738537626F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0499999999999998F, KeyframeAnimations.degreeVec(22.938926261462356F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.15F, KeyframeAnimations.degreeVec(24.75528258147577F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(20.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.35F, KeyframeAnimations.degreeVec(15.244717418524228F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4500000000000002F, KeyframeAnimations.degreeVec(17.061073738537647F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5500000000000003F, KeyframeAnimations.degreeVec(22.938926261462377F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6500000000000004F, KeyframeAnimations.degreeVec(24.755282581475765F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7500000000000004F, KeyframeAnimations.degreeVec(19.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8500000000000005F, KeyframeAnimations.degreeVec(15.244717418524218F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9500000000000006F, KeyframeAnimations.degreeVec(17.061073738537672F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0500000000000007F, KeyframeAnimations.degreeVec(22.93892626146239F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.150000000000001F, KeyframeAnimations.degreeVec(24.755282581475754F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(20.000000000000025F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.35F, KeyframeAnimations.degreeVec(15.244717418524234F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.45F, KeyframeAnimations.degreeVec(17.061073738537644F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5500000000000003F, KeyframeAnimations.degreeVec(22.938926261462374F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6500000000000004F, KeyframeAnimations.degreeVec(24.755282581475765F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER1(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-21.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-17.62235870926212F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-22.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-18.5305368692688F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-20.00000000000002F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-21.469463130731164F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-17.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-22.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-18.530536869268843F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-19.99999999999997F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-21.469463130731206F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-17.6223587092621F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-22.377641290737863F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-18.530536869268882F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-20.000000000000007F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(-21.469463130731164F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(-17.62235870926211F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(-22.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-18.53053686926884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER2(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.8658158883040749F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4333F, KeyframeAnimations.posVec(0.0F, 0.7434250450462033F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5333F, KeyframeAnimations.posVec(0.0F, -0.4063539423776003F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6333F, KeyframeAnimations.posVec(0.0F, -0.9945655928980761F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7333F, KeyframeAnimations.posVec(0.0F, -0.20832139807460268F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8332999999999999F, KeyframeAnimations.posVec(0.0F, 0.8658158883040747F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9332999999999999F, KeyframeAnimations.posVec(0.0F, 0.7434250450462047F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0332999999999999F, KeyframeAnimations.posVec(0.0F, -0.40635394237759603F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0F, -0.9945655928980762F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2333F, KeyframeAnimations.posVec(0.0F, -0.20832139807460118F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3333000000000002F, KeyframeAnimations.posVec(0.0F, 0.8658158883040755F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4333000000000002F, KeyframeAnimations.posVec(0.0F, 0.7434250450462025F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5333000000000003F, KeyframeAnimations.posVec(0.0F, -0.4063539423776039F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6333000000000004F, KeyframeAnimations.posVec(0.0F, -0.9945655928980757F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7333000000000005F, KeyframeAnimations.posVec(0.0F, -0.20832139807459793F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333000000000006F, KeyframeAnimations.posVec(0.0F, 0.8658158883040772F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333000000000007F, KeyframeAnimations.posVec(0.0F, 0.7434250450461956F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333000000000006F, KeyframeAnimations.posVec(0.0F, -0.40635394237760697F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333000000000006F, KeyframeAnimations.posVec(0.0F, -0.9945655928980753F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.posVec(0.0F, -0.8658158883040746F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2667F, KeyframeAnimations.posVec(0.0F, 0.20832139807460298F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3667000000000002F, KeyframeAnimations.posVec(0.0F, 0.9945655928980762F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4667000000000003F, KeyframeAnimations.posVec(0.0F, 0.40635394237759276F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5667000000000004F, KeyframeAnimations.posVec(0.0F, -0.743425045046206F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(10.002094395041144F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5167F, KeyframeAnimations.degreeVec(14.755929367956353F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6167F, KeyframeAnimations.degreeVec(12.937231602449684F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7167F, KeyframeAnimations.degreeVec(7.0593795951878775F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8167F, KeyframeAnimations.degreeVec(5.245365039364946F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9167F, KeyframeAnimations.degreeVec(10.002094395041148F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0167F, KeyframeAnimations.degreeVec(14.755929367956353F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1167F, KeyframeAnimations.degreeVec(12.937231602449693F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2167000000000001F, KeyframeAnimations.degreeVec(7.059379595187871F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3167000000000002F, KeyframeAnimations.degreeVec(5.24536503936495F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4167000000000003F, KeyframeAnimations.degreeVec(10.002094395041182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5167000000000004F, KeyframeAnimations.degreeVec(14.755929367956362F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6167000000000005F, KeyframeAnimations.degreeVec(12.937231602449671F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7167000000000006F, KeyframeAnimations.degreeVec(7.059379595187844F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8167000000000006F, KeyframeAnimations.degreeVec(5.245365039364961F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9167000000000007F, KeyframeAnimations.degreeVec(10.00209439504118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0167000000000006F, KeyframeAnimations.degreeVec(14.755929367956357F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0833F, KeyframeAnimations.degreeVec(14.331173836561533F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1833F, KeyframeAnimations.degreeVec(8.962490264595946F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2833F, KeyframeAnimations.degreeVec(5.027609883299871F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3833F, KeyframeAnimations.degreeVec(7.964403637959317F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4833000000000003F, KeyframeAnimations.degreeVec(13.714322377583327F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER4(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.000000000000002F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(5.244717418524233F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(7.061073738537633F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(12.938926261462363F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(14.755282581475772F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(10.00000000000001F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(5.244717418524235F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(7.061073738537632F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(12.938926261462363F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(14.755282581475768F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(9.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(5.244717418524228F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(7.061073738537646F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(12.938926261462406F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(14.755282581475752F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(10.000000000000005F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(5.244717418524234F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(7.061073738537644F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(12.938926261462376F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(14.755282581475765F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER5(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, 10.000000000000002F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.0395584540887925F, 0.0F, 8.530536869268817F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, 12.377641290737884F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(2.0336832153790056F, 0.0F, 7.622358709262117F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-3.7157241273869617F, 0.0F, 11.469463130731175F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-4.330127018922195F, 0.0F, 10.00000000000001F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(1.0395584540887828F, 0.0F, 8.530536869268808F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, 12.377641290737884F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.033683215378998F, 0.0F, 7.622358709262117F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-3.7157241273869728F, 0.0F, 11.46946313073118F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-4.330127018922192F, 0.0F, 9.999999999999986F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(1.0395584540888163F, 0.0F, 8.530536869268829F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, 12.37764129073788F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(2.033683215378967F, 0.0F, 7.622358709262101F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-3.715724127386984F, 0.0F, 11.469463130731222F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, 10.000000000000005F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(1.0395584540887977F, 0.0F, 8.530536869268813F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, 12.37764129073788F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(2.0336832153789843F, 0.0F, 7.622358709262112F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-3.7157241273869834F, 0.0F, 11.469463130731192F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.000000000000005F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.530536869268811F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.377641290737875F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.622358709262118F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.469463130731206F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER6(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, -10.000000000000002F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.0395584540887925F, 0.0F, -8.530536869268817F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, -12.377641290737884F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(2.0336832153790056F, 0.0F, -7.622358709262117F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-3.7157241273869617F, 0.0F, -11.469463130731175F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-4.330127018922195F, 0.0F, -10.00000000000001F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(1.0395584540887828F, 0.0F, -8.530536869268808F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, -12.377641290737884F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.033683215378998F, 0.0F, -7.622358709262117F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-3.7157241273869728F, 0.0F, -11.46946313073118F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-4.330127018922192F, 0.0F, -9.999999999999986F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(1.0395584540888163F, 0.0F, -8.530536869268829F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, -12.37764129073788F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(2.033683215378967F, 0.0F, -7.622358709262101F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-3.715724127386984F, 0.0F, -11.469463130731222F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, -10.000000000000005F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(1.0395584540887977F, 0.0F, -8.530536869268813F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, -12.37764129073788F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(2.0336832153789843F, 0.0F, -7.622358709262112F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-3.7157241273869834F, 0.0F, -11.469463130731192F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.000000000000005F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.530536869268811F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.377641290737875F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.622358709262118F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.469463130731206F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER7(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-5.6698729810778055F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-6.28427587261303F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-12.033683215378993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-14.972609476841367F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-11.039558454088805F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-5.669872981077815F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-6.2842758726130175F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-12.033683215379009F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-14.972609476841367F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-11.039558454088805F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-5.669872981077803F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-6.284275872613033F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-12.033683215379025F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-14.972609476841363F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-11.039558454088755F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(-5.669872981077794F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0833F, KeyframeAnimations.degreeVec(-5.668826163438468F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1833F, KeyframeAnimations.degreeVec(-11.037509735404054F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2833F, KeyframeAnimations.degreeVec(-14.97239011670013F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3833F, KeyframeAnimations.degreeVec(-12.035596362040682F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4833000000000003F, KeyframeAnimations.degreeVec(-6.285677622416673F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addCHATTER8(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-10.000000000000002F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-5.244717418524233F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-7.061073738537633F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-12.938926261462363F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-14.755282581475772F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-10.00000000000001F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-5.244717418524235F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-7.061073738537632F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-12.938926261462363F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-14.755282581475768F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-9.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-5.244717418524228F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-7.061073738537646F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-12.938926261462406F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-14.755282581475752F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(-9.99999999999997F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(-5.244717418524223F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-5.670920558479627F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-11.041606990373015F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3667000000000002F, KeyframeAnimations.degreeVec(-14.972827964490381F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4667000000000003F, KeyframeAnimations.degreeVec(-12.031769711887964F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5667000000000004F, KeyframeAnimations.degreeVec(-6.28287477476897F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_10(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-24.33012701892219F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-18.96044154591121F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-15.027390523158633F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-17.966316784620993F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-23.715724127386963F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-24.330127018922195F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-18.960441545911216F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-15.027390523158633F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-17.966316784621F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-23.715724127386974F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-24.33012701892219F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-18.960441545911184F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-5.668826163438473F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000002F, KeyframeAnimations.degreeVec(-6.285677622416655F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000002F, KeyframeAnimations.degreeVec(-12.035596362040707F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000003F, KeyframeAnimations.degreeVec(-14.972390116700126F, 0.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_11(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_12(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_13(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-34.75528258147577F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-32.93892626146237F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-27.061073738537637F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-25.24471741852423F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-29.99999999999999F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-34.75528258147577F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-32.93892626146237F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-27.061073738537637F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-25.244717418524232F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-30.000000000000014F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(-54.32907944152037F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6833F, KeyframeAnimations.degreeVec(-53.717125225231015F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7833F, KeyframeAnimations.degreeVec(-47.968230288112F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8833000000000002F, KeyframeAnimations.degreeVec(-45.02717203550962F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_14(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.9167F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_15(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.938926261462365F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.755282581475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.755282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.9389262614623703F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.9389262614623606F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.755282581475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.755282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.938926261462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.938926261462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.75528258147577F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.755282581475766F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.93892626146236F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(45.0F, -15.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(90.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(81.3397459621556F, -4.999999999999996F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(82.56855174522606F, -16.691306063588584F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(94.06736643075799F, -19.135454576426014F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(99.94521895368274F, -8.954715367323463F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(92.07911690817761F, -0.21852399266195022F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(81.33974596215563F, -4.999999999999986F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(82.56855174522603F, -16.69130606358857F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(94.06736643075801F, -19.135454576426007F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(99.94521895368274F, -8.954715367323466F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(92.07911690817761F, -0.2185239926619449F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(81.3397459621556F, -4.999999999999999F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(82.56855174522605F, -16.69130606358858F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(94.06736643075804F, -19.135454576425996F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(99.94521895368273F, -8.954715367323432F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(92.07911690817758F, -0.218523992661936F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -2.0F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0.0F, -2.0F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_18(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.330127018922192F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.7157241273869728F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.0395584540887994F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0336832153789945F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.330127018922189F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.71572412738697F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.0395584540887957F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0336832153789937F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.330127018922194F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.715724127386965F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.039558454088796F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.033683215379001F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_20(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-24.33012701892219F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-18.96044154591121F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-15.027390523158633F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-17.966316784620993F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-23.715724127386963F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-24.330127018922195F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-18.960441545911216F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-15.027390523158633F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-17.966316784621F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-23.715724127386974F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-24.33012701892219F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-18.960441545911184F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667F, KeyframeAnimations.degreeVec(-5.668826163438473F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000002F, KeyframeAnimations.degreeVec(-6.285677622416655F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000002F, KeyframeAnimations.degreeVec(-12.035596362040707F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000003F, KeyframeAnimations.degreeVec(-14.972390116700126F, 0.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_21(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_22(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_23(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-34.75528258147577F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-32.93892626146237F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-27.061073738537637F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-25.24471741852423F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-29.99999999999999F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-34.75528258147577F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-32.93892626146237F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-27.061073738537637F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-25.244717418524232F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-30.000000000000014F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(-54.32907944152037F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6833F, KeyframeAnimations.degreeVec(-53.717125225231015F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7833F, KeyframeAnimations.degreeVec(-47.968230288112F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8833000000000002F, KeyframeAnimations.degreeVec(-45.02717203550962F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_24(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.9167F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_25(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.938926261462365F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.755282581475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.755282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.9389262614623703F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.9389262614623606F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.755282581475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.755282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.938926261462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.938926261462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.75528258147577F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.755282581475766F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.93892626146236F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_26(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.330127018922192F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.7157241273869728F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.0395584540887994F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0336832153789945F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.330127018922189F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.71572412738697F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 1.0395584540887957F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0336832153789937F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.330127018922194F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.715724127386965F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -1.039558454088796F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.033683215379001F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_27(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(45.0F, 15.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(90.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(81.3397459621556F, 4.999999999999996F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(82.56855174522606F, 16.691306063588584F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(94.06736643075799F, 19.135454576426014F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(99.94521895368274F, 8.954715367323463F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(92.07911690817761F, 0.21852399266195022F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(81.33974596215563F, 4.999999999999986F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(82.56855174522603F, 16.69130606358857F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(94.06736643075801F, 19.135454576426007F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(99.94521895368274F, 8.954715367323466F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(92.07911690817761F, 0.2185239926619449F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(81.3397459621556F, 4.999999999999999F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(82.56855174522605F, 16.69130606358858F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(94.06736643075804F, 19.135454576425996F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(99.94521895368273F, 8.954715367323432F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(92.07911690817758F, 0.218523992661936F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSCRATCH_28(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -2.0F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0.0F, -2.0F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addSCRATCH_29(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPREEN_10(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.32907944152038F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -1.0416069903730099F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.97282796449038F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -2.031769711888009F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 3.7171252252310145F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.329079441520377F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -1.0416069903730172F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.972827964490383F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -2.0317697118879776F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 3.717125225231031F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.3290794415203635F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -1.0416069903730334F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000007F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.972827964490385F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000008F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -2.0317697118879625F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.066700000000001F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 3.717125225231042F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.329079441520373F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -1.041606990373015F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3667000000000002F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.9728279644903814F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4667000000000003F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -2.031769711887964F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5667000000000004F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 3.71712522523103F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.664439788509341F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.075018303074752F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8667000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0709216693563337F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9667000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.425839952132101F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0667000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.944339768210298F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1667000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.664439788509409F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2667000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.075018303074877F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3667000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0709216693563386F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.466700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.425839952132104F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.566700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.944339768210282F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.666700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.664439788509478F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.766700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.0750183030750025F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.8333F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_11(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_12(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-94.3301270189222F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-93.71572412738698F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-87.966316784621F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-85.02739052315863F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-88.9604415459112F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-94.33012701892218F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-93.71572412738698F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-87.96631678462099F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-85.02739052315863F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-88.9604415459112F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-94.3301270189222F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-93.71572412738696F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-87.96631678462097F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-85.02739052315864F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-88.96044154591125F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-94.33012701892218F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(-93.71572412738698F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(-87.96631678462097F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(-85.02739052315863F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-88.96044154591121F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.660254037844368F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.067366430758033F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0791169081775616F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.431448254773922F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.945218953682716F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.660254037844473F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.067366430758158F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0791169081774274F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.431448254773829F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.94521895368273F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.660254037844469F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.067366430758153F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0791169081774323F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.431448254773738F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.945218953682701F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_13(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 1.5F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 1.5F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_14(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.9995811209917704F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4333F, KeyframeAnimations.posVec(0.0F, 1.9509269921270112F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5333F, KeyframeAnimations.posVec(0.0F, 1.5881240809624257F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6333F, KeyframeAnimations.posVec(0.0F, 0.41255367951006383F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7333F, KeyframeAnimations.posVec(0.0F, 0.04881412640872973F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8332999999999999F, KeyframeAnimations.posVec(0.0F, 0.9995811209917697F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9332999999999999F, KeyframeAnimations.posVec(0.0F, 1.9509269921270103F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0332999999999999F, KeyframeAnimations.posVec(0.0F, 1.588124080962428F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0F, 0.4125536795100626F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2333F, KeyframeAnimations.posVec(0.0F, 0.048814126408729064F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3333000000000002F, KeyframeAnimations.posVec(0.0F, 0.999581120991773F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4333000000000002F, KeyframeAnimations.posVec(0.0F, 1.9509269921270107F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5333000000000003F, KeyframeAnimations.posVec(0.0F, 1.588124080962421F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6333000000000004F, KeyframeAnimations.posVec(0.0F, 0.4125536795100585F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7333000000000005F, KeyframeAnimations.posVec(0.0F, 0.04881412640873117F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.posVec(0.0F, 0.9995811209917692F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333F, KeyframeAnimations.posVec(0.0F, 1.9509269921270116F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333F, KeyframeAnimations.posVec(0.0F, 1.5881240809624242F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333F, KeyframeAnimations.posVec(0.0F, 0.4125536795100615F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2333000000000003F, KeyframeAnimations.posVec(0.0F, 0.04881412640872895F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.6667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_15(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.0F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-38.66234767312304F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-37.42864475516669F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-25.928807275918633F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-20.05521976659974F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-27.924980529191927F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-38.66234767312304F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-37.428644755166665F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-25.928807275918587F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-20.055219766599752F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-27.92498052919198F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-38.66234767312307F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-37.428644755166644F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-30.004188790082306F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-20.490730078729882F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-24.11875919037576F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-35.874463204899385F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2333000000000003F, KeyframeAnimations.degreeVec(-39.51185873591271F, -30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.656062209079707F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.059711703806918F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.08731068779451F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.43705134173929F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7333000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.94609115921767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8333000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.656062209079812F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9333000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.059711703806848F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0333000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0873106877943757F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1333000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.437051341739197F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2333000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.946091159217655F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.333300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.65606220907988F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.433300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.059711703807103F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.533300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.08731068779438F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.633300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.437051341739106F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_16(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.6667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(0.0F, -30.0F, 60.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 10.0F, 70.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, 34.33012701892219F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.0395584540887925F, 0.0F, 28.96044154591121F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, 25.027390523158633F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(2.0336832153790056F, 0.0F, 27.966316784620993F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-3.7157241273869617F, 0.0F, 33.71572412738696F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-4.330127018922195F, 0.0F, 34.3301270189222F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(1.0395584540887828F, 0.0F, 28.960441545911216F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, 25.027390523158633F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.033683215378998F, 0.0F, 27.966316784621F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-3.7157241273869728F, 0.0F, 33.71572412738697F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-4.330127018922192F, 0.0F, 34.33012701892219F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(1.0395584540888163F, 0.0F, 28.960441545911184F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, 25.02739052315863F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(2.033683215378967F, 0.0F, 27.966316784621032F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-3.715724127386984F, 0.0F, 33.715724127386984F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, 34.33012701892219F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(1.0395584540887977F, 0.0F, 28.960441545911202F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, 25.02739052315863F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(2.0336832153789843F, 0.0F, 27.966316784621014F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-3.7157241273869834F, 0.0F, 33.715724127386984F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.679491924311264F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 68.13473286151607F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.15823381635512F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 45.137103490452155F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 79.89043790736542F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.67949192431105F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 68.13473286151631F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.15823381635485F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 45.13710349045234F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 79.89043790736545F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.679491924311066F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 68.13473286151631F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.15823381635487F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 45.137103490452525F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 79.8904379073654F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_18(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, -2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPREEN_19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -29.99790560495887F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -25.244070632043645F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -27.0627683975503F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -32.940620404812115F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -34.75463496063505F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -29.997905604958863F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -25.24407063204364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -27.06276839755033F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -32.94062040481216F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -34.75463496063505F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -29.997905604958838F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -25.244070632043638F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000007F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -27.062768397550357F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000008F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -32.94062040481216F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.066700000000001F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -34.754634960635045F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -29.997905604958856F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2667F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -25.24407063204365F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3667000000000002F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -27.062768397550315F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4667000000000003F, KeyframeAnimations.degreeVec(0.0F, -5.0F, -32.94062040481214F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -77.32050807568874F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -51.86526713848394F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -55.84176618364488F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -74.86289650954784F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.10956209263457F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -77.32050807568895F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -51.86526713848369F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -55.84176618364515F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -74.86289650954765F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.10956209263454F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -77.32050807568893F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -51.865267138483695F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -55.841766183645134F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -74.86289650954748F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.1095620926346F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_110(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.464466094067262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-5.061558297024311F, 3.090169943749474F, 1.545084971874737F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-5.544967379058161F, 5.877852522924732F, 2.938926261462366F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-6.464466094067262F, 7.071067811865475F, 3.5355339059327373F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(-9.217827674798846F, 8.910065241883679F, 4.455032620941839F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(-12.26995249869773F, 9.876883405951377F, 4.938441702975688F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5499999999999999F, KeyframeAnimations.degreeVec(-14.455032620941836F, 9.876883405951379F, 4.938441702975689F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6499999999999999F, KeyframeAnimations.degreeVec(-14.93844170297569F, 8.91006524188368F, 4.45503262094184F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(6.464466094067261F, 7.0710678118654755F, 3.5355339059327378F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.85F, KeyframeAnimations.degreeVec(9.217827674798844F, 4.539904997395468F, 2.269952498697734F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.95F, KeyframeAnimations.degreeVec(12.269952498697737F, 1.5643446504023097F, 0.7821723252011549F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.05F, KeyframeAnimations.degreeVec(14.45503262094184F, -1.5643446504023073F, -0.7821723252011537F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1500000000000001F, KeyframeAnimations.degreeVec(14.938441702975688F, -4.539904997395471F, -2.2699524986977355F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2500000000000002F, KeyframeAnimations.degreeVec(13.535533905932736F, -7.071067811865477F, -3.5355339059327386F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3500000000000003F, KeyframeAnimations.degreeVec(10.782172325201143F, -8.910065241883682F, -4.455032620941841F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4500000000000004F, KeyframeAnimations.degreeVec(7.730047501302256F, -9.876883405951379F, -4.938441702975689F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5500000000000005F, KeyframeAnimations.degreeVec(5.544967379058152F, -9.876883405951375F, -4.9384417029756875F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6500000000000006F, KeyframeAnimations.degreeVec(5.061558297024314F, -8.910065241883672F, -4.455032620941836F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7500000000000007F, KeyframeAnimations.degreeVec(6.4644660940672765F, -7.071067811865465F, -3.5355339059327324F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8500000000000008F, KeyframeAnimations.degreeVec(9.217827674798865F, -4.539904997395446F, -2.269952498697723F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9500000000000008F, KeyframeAnimations.degreeVec(12.269952498697759F, -1.5643446504022849F, -0.7821723252011424F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0500000000000007F, KeyframeAnimations.degreeVec(14.455032620941848F, 1.5643446504023237F, 0.7821723252011619F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.150000000000001F, KeyframeAnimations.degreeVec(14.938441702975686F, 4.539904997395489F, 2.2699524986977444F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(3.535533905932737F, 7.071067811865467F, 3.5355339059327333F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.35F, KeyframeAnimations.degreeVec(0.782172325201153F, 8.910065241883677F, 4.4550326209418385F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.45F, KeyframeAnimations.degreeVec(-2.269952498697743F, 9.876883405951379F, 4.938441702975689F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5500000000000003F, KeyframeAnimations.degreeVec(-4.455032620941844F, 9.876883405951377F, 4.938441702975688F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6500000000000004F, KeyframeAnimations.degreeVec(-4.9384417029756875F, 8.910065241883675F, 4.455032620941838F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-3.5355339059327435F, 0.0F, -8.660254037844394F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.85F, KeyframeAnimations.degreeVec(-0.7821723252011624F, 0.0F, 9.945218953682732F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.95F, KeyframeAnimations.degreeVec(2.2699524986977266F, 0.0F, -7.431448254773931F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0500000000000003F, KeyframeAnimations.degreeVec(4.455032620941843F, 0.0F, 2.079116908177576F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1500000000000004F, KeyframeAnimations.degreeVec(4.9384417029756875F, 0.0F, 4.06736643075789F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2500000000000004F, KeyframeAnimations.degreeVec(3.535533905932718F, 0.0F, -8.660254037844325F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3500000000000005F, KeyframeAnimations.degreeVec(0.7821723252011279F, 0.0F, 9.945218953682746F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.4500000000000006F, KeyframeAnimations.degreeVec(-2.2699524986977417F, 0.0F, -7.431448254774024F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.5500000000000007F, KeyframeAnimations.degreeVec(-4.455032620941843F, 0.0F, 2.0791169081777103F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.650000000000001F, KeyframeAnimations.degreeVec(-4.9384417029756875F, 0.0F, 4.067366430757894F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.750000000000001F, KeyframeAnimations.degreeVec(-3.5355339059327315F, 0.0F, -8.660254037844327F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.850000000000001F, KeyframeAnimations.degreeVec(-0.7821723252011109F, 0.0F, 9.945218953682776F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.950000000000001F, KeyframeAnimations.degreeVec(2.2699524986977733F, 0.0F, -7.431448254774114F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-6.464466094067262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_111(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.9411428382689055F, -8.660254037844386F, -4.330127018922193F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(2.687759621589752F, -6.691306063588582F, -3.345653031794291F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(6.290029259590679F, -4.0673664307580015F, -2.0336832153790008F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(7.489721510659304F, -1.0452846326765335F, -0.5226423163382667F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(7.244850090281963F, -0.0010471975492826696F, -0.0005235987746413348F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4333F, KeyframeAnimations.degreeVec(4.721123567367441F, 3.0891739827526274F, 1.5445869913763137F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5333F, KeyframeAnimations.degreeVec(0.39408830680671475F, 5.877005290081962F, 2.938502645040981F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-4.083475292385285F, 8.08955437211445F, 4.044777186057225F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-7.001290122106518F, 9.51024150896483F, 4.755120754482415F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8333F, KeyframeAnimations.degreeVec(2.7551499097180363F, 9.999999945168865F, 4.999999972584432F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9333F, KeyframeAnimations.degreeVec(5.278876432632559F, 9.510888712643222F, 4.755444356321611F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0333F, KeyframeAnimations.degreeVec(9.605911693193294F, 8.090785426665855F, 4.0453927133329275F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1333000000000002F, KeyframeAnimations.degreeVec(14.083475292385291F, 5.8786996913096345F, 2.9393498456548173F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2333000000000003F, KeyframeAnimations.degreeVec(17.00129012210652F, 3.0911658708588092F, 1.5455829354294046F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3333000000000004F, KeyframeAnimations.degreeVec(17.244850090281957F, 0.001047197549276684F, 0.000523598774638342F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4333000000000005F, KeyframeAnimations.degreeVec(14.721123567367428F, -3.089173982752642F, -1.544586991376321F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5333000000000006F, KeyframeAnimations.degreeVec(10.394088306806694F, -5.87700529008197F, -2.938502645040985F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6333000000000006F, KeyframeAnimations.degreeVec(5.9165247076146885F, -8.089554372114463F, -4.044777186057232F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7333000000000007F, KeyframeAnimations.degreeVec(2.9987098778934715F, -9.510241508964839F, -4.755120754482419F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333000000000008F, KeyframeAnimations.degreeVec(2.755149909718046F, -9.999999945168865F, -4.999999972584432F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.933300000000001F, KeyframeAnimations.degreeVec(5.278876432632593F, -9.510888712643217F, -4.7554443563216084F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.033300000000001F, KeyframeAnimations.degreeVec(9.605911693193333F, -8.09078542666584F, -4.04539271333292F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.133300000000001F, KeyframeAnimations.degreeVec(14.083475292385323F, -5.87869969130961F, -2.939349845654805F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.233300000000001F, KeyframeAnimations.degreeVec(17.001290122106532F, -3.0911658708587852F, -1.5455829354293926F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(7.244443697168008F, -2.588190451025207F, -1.2940952255126035F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.35F, KeyframeAnimations.degreeVec(7.001853198729014F, 0.5233595624294388F, 0.2616797812147194F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.45F, KeyframeAnimations.degreeVec(4.084792762612694F, 3.5836794954530116F, 1.7918397477265058F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5500000000000003F, KeyframeAnimations.degreeVec(-0.3925196718220897F, 6.293203910498382F, 3.146601955249191F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6500000000000004F, KeyframeAnimations.degreeVec(-4.7199029328738F, 8.386705679454245F, 4.1933528397271225F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-7.244443697168012F, 0.0F, -8.66025403784435F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.85F, KeyframeAnimations.degreeVec(-7.001853198729014F, 0.0F, 4.067366430757934F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.95F, KeyframeAnimations.degreeVec(-4.084792762612706F, 0.0F, 2.0791169081776673F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0500000000000003F, KeyframeAnimations.degreeVec(0.3925196718220754F, 0.0F, -7.4314482547739935F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1500000000000004F, KeyframeAnimations.degreeVec(4.719902932873799F, 0.0F, 9.945218953682726F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2500000000000004F, KeyframeAnimations.degreeVec(7.244443697168018F, 0.0F, -8.660254037844417F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3500000000000005F, KeyframeAnimations.degreeVec(7.0018531987290045F, 0.0F, 4.067366430758059F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.4500000000000006F, KeyframeAnimations.degreeVec(4.084792762612684F, 0.0F, 2.079116908177533F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.5500000000000007F, KeyframeAnimations.degreeVec(-0.3925196718221011F, 0.0F, -7.431448254773807F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.650000000000001F, KeyframeAnimations.degreeVec(-4.719902932873798F, 0.0F, 9.945218953682712F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.750000000000001F, KeyframeAnimations.degreeVec(-7.244443697168018F, 0.0F, -8.660254037844416F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.850000000000001F, KeyframeAnimations.degreeVec(-7.001853198728987F, 0.0F, 4.067366430758314F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.950000000000001F, KeyframeAnimations.degreeVec(-4.084792762612662F, 0.0F, 2.0791169081772596F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-1.9411428382689235F, -8.66025403784439F, -4.330127018922195F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_112(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-1.3376523268769667F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-2.5713552448333115F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-14.071192724081367F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-19.94478023340026F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-12.075019470808071F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-1.3376523268769631F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-2.5713552448333328F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-14.071192724081413F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-19.944780233400248F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-12.075019470808021F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-1.3376523268769276F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-2.571355244833356F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-9.995811209917692F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-19.509269921270118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-15.881240809624241F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-4.125536795100615F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2333000000000003F, KeyframeAnimations.degreeVec(-0.48814126408728953F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_113(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_114(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5417F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-9.329079441520381F, 0.0F, -52.16453972076019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-3.95839300962699F, 0.0F, -49.479196504813494F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-0.02717203550962033F, 0.0F, -47.51358601775481F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-2.968230288111991F, 0.0F, -48.984115144056F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-8.717125225231015F, 0.0F, -51.85856261261551F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-9.329079441520378F, 0.0F, -52.16453972076019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-3.958393009626983F, 0.0F, -49.479196504813494F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-0.027172035509616776F, 0.0F, -47.51358601775481F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-2.9682302881120224F, 0.0F, -48.98411514405601F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-8.717125225231031F, 0.0F, -51.858562612615515F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-9.329079441520364F, 0.0F, -52.16453972076018F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-3.958393009626967F, 0.0F, -49.47919650481348F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000007F, KeyframeAnimations.degreeVec(-0.027172035509615F, 0.0F, -47.513586017754804F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000008F, KeyframeAnimations.degreeVec(-2.9682302881120375F, 0.0F, -48.98411514405602F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.999999999999995F, 0.0F, -50.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(-9.755282581475766F, 0.0F, -52.377641290737884F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(-7.938926261462356F, 0.0F, -51.46946313073118F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(-2.0610737385376243F, 0.0F, -48.530536869268815F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-0.24471741852423534F, 0.0F, -47.622358709262116F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_115(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 75.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 75.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPREEN_116(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_117(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_118(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(8.530536869268817F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(8.530536869268817F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(11.469463130731182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(11.469463130731185F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(10.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(8.53053686926882F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(8.530536869268817F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(10.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(11.469463130731185F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(11.469463130731173F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(9.999999999999993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(8.530536869268811F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(7.622358709262114F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(7.622358709262119F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(8.53053686926883F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(10.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(7.622358709262117F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(8.530536869268829F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(11.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(9.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(7.622358709262112F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(8.530536869268829F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(11.469463130731194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(9.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(7.622358709262101F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(8.530536869268857F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(11.469463130731222F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(12.37764129073787F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_119(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, -0.14694631307311828F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, -0.1469463130731183F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, 0.14694631307311826F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, 0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, 0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, 0.1469463130731185F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, -0.14694631307311803F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311834F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, 0.14694631307311856F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, 0.2377641290737885F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, 0.23776412907378802F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, 0.14694631307311729F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.1469463130731189F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.23776412907378863F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.23776412907378816F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311695F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, -0.2377641290737883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, -0.14694631307311712F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, 0.146946313073118F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.23776412907378883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.14694631307311717F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, 0.1469463130731194F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, -0.2377641290737899F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311434F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, 0.14694631307312223F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, 0.23776412907378688F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_120(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(11.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(11.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(8.530536869268818F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(8.530536869268815F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(9.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(11.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(11.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(9.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(8.530536869268815F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(7.622358709262115F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(7.6223587092621194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(8.530536869268827F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(10.000000000000007F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(11.469463130731189F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(12.377641290737886F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(11.46946313073117F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(9.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(11.469463130731171F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(8.53053686926882F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(7.62235870926212F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(10.000000000000014F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(12.377641290737888F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(11.469463130731171F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(8.530536869268806F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(7.62235870926212F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(10.000000000000014F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(12.377641290737898F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(11.469463130731143F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(8.530536869268778F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(7.622358709262131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_121(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, -0.32366442431225806F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, -0.21468304511145397F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, -0.21468304511145397F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, -0.32366442431225806F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.49999999999999994F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, -0.6763355756877419F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, -0.785316954888546F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, -0.7853169548885461F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, -0.6763355756877422F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, -0.5000000000000003F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, -0.3236644243122584F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, -0.21468304511145397F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -0.21468304511145392F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, -0.323664424312258F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, -0.5000000000000004F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, -0.6763355756877423F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, -0.7853169548885461F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, -0.7853169548885457F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, -0.6763355756877407F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.49999999999999906F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.32366442431225734F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.21468304511145364F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.2146830451114542F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.32366442431225967F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, -0.5000000000000003F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, -0.21468304511145403F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, -0.3236644243122595F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, -0.6763355756877416F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, -0.7853169548885455F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.49999999999999833F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.21468304511145342F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.3236644243122594F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.6763355756877433F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.7853169548885455F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, -0.4999999999999984F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, -0.21468304511145214F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, -0.32366442431226283F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, -0.6763355756877467F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, -0.7853169548885442F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_122(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_123(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-1.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-1.4694631307311832F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.4694631307311825F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(1.4694631307311852F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-1.4694631307311803F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-1.4694631307311834F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(1.4694631307311856F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(2.377641290737885F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(2.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(1.4694631307311727F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(-1.469463130731189F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(-2.3776412907378863F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(-2.3776412907378814F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(-1.4694631307311696F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(-2.377641290737883F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(-1.4694631307311712F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(1.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(-2.377641290737888F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(-1.4694631307311719F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(1.469463130731194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(-2.377641290737899F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(-1.4694631307311434F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(1.4694631307312223F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(2.377641290737869F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_124(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, -0.14694631307311828F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, -0.1469463130731183F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, 0.14694631307311826F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, 0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, 0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, 0.1469463130731185F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, -0.14694631307311803F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311834F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, 0.14694631307311856F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, 0.2377641290737885F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, 0.23776412907378802F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, 0.14694631307311729F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.1469463130731189F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.23776412907378863F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.23776412907378816F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311695F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, -0.2377641290737883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, -0.14694631307311712F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, 0.146946313073118F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.23776412907378883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.14694631307311717F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, 0.1469463130731194F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, -0.2377641290737899F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311434F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, 0.14694631307312223F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, 0.23776412907378688F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_125(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(1.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(1.4694631307311832F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-1.4694631307311825F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-1.4694631307311852F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(1.4694631307311803F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(1.4694631307311834F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-1.4694631307311856F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-2.377641290737885F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-2.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-1.4694631307311727F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(1.469463130731189F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(2.3776412907378863F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(2.3776412907378814F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(1.4694631307311696F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(2.377641290737883F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(1.4694631307311712F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(-1.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(-2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(2.377641290737888F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(1.4694631307311719F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(-1.469463130731194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(-2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(2.377641290737899F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(1.4694631307311434F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(-1.4694631307312223F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(-2.377641290737869F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_126(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, 0.07633557568774194F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, 0.18531695488854602F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, 0.18531695488854602F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, 0.07633557568774196F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.09999999999999996F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, -0.2763355756877419F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, -0.385316954888546F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, -0.3853169548885461F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, -0.2763355756877422F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, -0.10000000000000034F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, 0.07633557568774163F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, 0.18531695488854602F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, 0.18531695488854608F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, 0.07633557568774199F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, -0.10000000000000042F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, -0.27633557568774225F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, -0.3853169548885462F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, -0.38531695488854567F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, -0.27633557568774075F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.09999999999999909F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, 0.07633557568774266F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, 0.18531695488854635F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, 0.1853169548885458F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, 0.07633557568774033F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, -0.10000000000000037F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, 0.18531695488854596F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, 0.07633557568774052F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, -0.2763355756877416F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, -0.38531695488854556F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.09999999999999831F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, 0.18531695488854658F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, 0.0763355756877406F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.27633557568774325F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.38531695488854556F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, -0.09999999999999838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, 0.18531695488854785F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, 0.07633557568773719F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, -0.2763355756877467F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, -0.3853169548885442F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_127(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_128(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_20(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.32907944152038F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 1.0416069903730099F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.97282796449038F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 2.031769711888009F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -3.7171252252310145F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.329079441520377F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 1.0416069903730172F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.972827964490383F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 2.0317697118879776F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -3.717125225231031F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.3290794415203635F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 1.0416069903730334F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000007F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.972827964490385F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000008F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 2.0317697118879625F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.066700000000001F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -3.717125225231042F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -4.329079441520373F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 1.041606990373015F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3667000000000002F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 4.9728279644903814F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4667000000000003F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 2.031769711887964F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5667000000000004F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -3.71712522523103F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.664439788509341F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.075018303074752F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8667000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0709216693563337F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9667000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.425839952132101F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0667000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.944339768210298F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1667000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.664439788509409F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2667000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.075018303074877F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3667000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0709216693563386F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.466700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.425839952132104F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.566700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.944339768210282F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.666700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.664439788509478F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.766700000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.0750183030750025F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.8333F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_21(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6667F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.8333F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_22(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-94.3301270189222F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-93.71572412738698F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-87.966316784621F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-85.02739052315863F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-88.9604415459112F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-94.33012701892218F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-93.71572412738698F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-87.96631678462099F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-85.02739052315863F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-88.9604415459112F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-94.3301270189222F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-93.71572412738696F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-87.96631678462097F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-85.02739052315864F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-88.96044154591125F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-94.33012701892218F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(-93.71572412738698F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(-87.96631678462097F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(-85.02739052315863F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-88.96044154591121F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.660254037844368F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.067366430758033F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0791169081775616F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.431448254773922F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.945218953682716F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.660254037844473F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.067366430758158F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0791169081774274F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.431448254773829F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.94521895368273F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 8.660254037844469F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.067366430758153F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.0791169081774323F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.431448254773738F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.945218953682701F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_23(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 1.5F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 1.5F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_24(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.9995811209917704F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4333F, KeyframeAnimations.posVec(0.0F, 1.9509269921270112F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5333F, KeyframeAnimations.posVec(0.0F, 1.5881240809624257F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6333F, KeyframeAnimations.posVec(0.0F, 0.41255367951006383F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7333F, KeyframeAnimations.posVec(0.0F, 0.04881412640872973F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8332999999999999F, KeyframeAnimations.posVec(0.0F, 0.9995811209917697F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9332999999999999F, KeyframeAnimations.posVec(0.0F, 1.9509269921270103F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0332999999999999F, KeyframeAnimations.posVec(0.0F, 1.588124080962428F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1333F, KeyframeAnimations.posVec(0.0F, 0.4125536795100626F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2333F, KeyframeAnimations.posVec(0.0F, 0.048814126408729064F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3333000000000002F, KeyframeAnimations.posVec(0.0F, 0.999581120991773F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4333000000000002F, KeyframeAnimations.posVec(0.0F, 1.9509269921270107F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5333000000000003F, KeyframeAnimations.posVec(0.0F, 1.588124080962421F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6333000000000004F, KeyframeAnimations.posVec(0.0F, 0.4125536795100585F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7333000000000005F, KeyframeAnimations.posVec(0.0F, 0.04881412640873117F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.posVec(0.0F, 0.9995811209917692F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333F, KeyframeAnimations.posVec(0.0F, 1.9509269921270116F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333F, KeyframeAnimations.posVec(0.0F, 1.5881240809624242F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333F, KeyframeAnimations.posVec(0.0F, 0.4125536795100615F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2333000000000003F, KeyframeAnimations.posVec(0.0F, 0.04881412640872895F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.6667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_25(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.0F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-38.66234767312304F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-37.42864475516669F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-25.928807275918633F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-20.05521976659974F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-27.924980529191927F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-38.66234767312304F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-37.428644755166665F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-25.928807275918587F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-20.055219766599752F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-27.92498052919198F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-38.66234767312307F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-37.428644755166644F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-30.004188790082306F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-20.490730078729882F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-24.11875919037576F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-35.874463204899385F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2333000000000003F, KeyframeAnimations.degreeVec(-39.51185873591271F, 30.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.656062209079707F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.059711703806918F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.08731068779451F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.43705134173929F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7333000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.94609115921767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8333000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.656062209079812F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9333000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.059711703806848F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0333000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.0873106877943757F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1333000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.437051341739197F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2333000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.946091159217655F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.333300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -8.65606220907988F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.433300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.059711703807103F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.533300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.08731068779438F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.633300000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.437051341739106F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.6667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_26(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.6667F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_27(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 30.00209439504113F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 34.755929367956355F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 32.9372316024497F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 27.059379595187885F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 25.245365039364945F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 30.002094395041137F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 34.755929367956355F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 32.93723160244967F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 27.059379595187842F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 25.24536503936495F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 30.002094395041162F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 34.75592936795636F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000007F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 32.93723160244964F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000008F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 27.059379595187846F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.066700000000001F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 25.245365039364955F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 30.002094395041144F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2667F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 34.755929367956355F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3667000000000002F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 32.937231602449685F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4667000000000003F, KeyframeAnimations.degreeVec(0.0F, 5.0F, 27.05937959518786F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.679491924311264F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 68.13473286151607F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.15823381635512F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 45.137103490452155F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 79.89043790736542F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.67949192431105F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 68.13473286151631F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.15823381635485F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 45.13710349045234F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 79.89043790736545F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.679491924311066F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 68.13473286151631F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 64.15823381635487F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 45.137103490452525F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 79.8904379073654F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_28(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(0.0F, 30.0F, -60.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, -10.0F, -70.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, -34.33012701892219F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.0395584540887925F, 0.0F, -28.96044154591121F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, -25.027390523158633F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(2.0336832153790056F, 0.0F, -27.966316784620993F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-3.7157241273869617F, 0.0F, -33.71572412738696F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(-4.330127018922195F, 0.0F, -34.3301270189222F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(1.0395584540887828F, 0.0F, -28.960441545911216F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(4.972609476841367F, 0.0F, -25.027390523158633F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.033683215378998F, 0.0F, -27.966316784621F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-3.7157241273869728F, 0.0F, -33.71572412738697F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(-4.330127018922192F, 0.0F, -34.33012701892219F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(1.0395584540888163F, 0.0F, -28.960441545911184F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, -25.02739052315863F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(2.033683215378967F, 0.0F, -27.966316784621032F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-3.715724127386984F, 0.0F, -33.715724127386984F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.330127018922193F, 0.0F, -34.33012701892219F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(1.0395584540887977F, 0.0F, -28.960441545911202F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(4.9726094768413684F, 0.0F, -25.02739052315863F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(2.0336832153789843F, 0.0F, -27.966316784621014F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-3.7157241273869834F, 0.0F, -33.715724127386984F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -77.32050807568874F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -51.86526713848394F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -55.84176618364488F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -74.86289650954784F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.10956209263457F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -77.32050807568895F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -51.86526713848369F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -55.84176618364515F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -74.86289650954765F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.10956209263454F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -77.32050807568893F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -51.865267138483695F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -55.841766183645134F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -74.86289650954748F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -40.1095620926346F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_29(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, -2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPREEN_210(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.464466094067262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-5.061558297024311F, 3.090169943749474F, 1.545084971874737F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-5.544967379058161F, 5.877852522924732F, 2.938926261462366F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-6.464466094067262F, 7.071067811865475F, 3.5355339059327373F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(-9.217827674798846F, 8.910065241883679F, 4.455032620941839F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(-12.26995249869773F, 9.876883405951377F, 4.938441702975688F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5499999999999999F, KeyframeAnimations.degreeVec(-14.455032620941836F, 9.876883405951379F, 4.938441702975689F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6499999999999999F, KeyframeAnimations.degreeVec(-14.93844170297569F, 8.91006524188368F, 4.45503262094184F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(6.464466094067261F, 7.0710678118654755F, 3.5355339059327378F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.85F, KeyframeAnimations.degreeVec(9.217827674798844F, 4.539904997395468F, 2.269952498697734F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.95F, KeyframeAnimations.degreeVec(12.269952498697737F, 1.5643446504023097F, 0.7821723252011549F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.05F, KeyframeAnimations.degreeVec(14.45503262094184F, -1.5643446504023073F, -0.7821723252011537F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1500000000000001F, KeyframeAnimations.degreeVec(14.938441702975688F, -4.539904997395471F, -2.2699524986977355F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2500000000000002F, KeyframeAnimations.degreeVec(13.535533905932736F, -7.071067811865477F, -3.5355339059327386F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3500000000000003F, KeyframeAnimations.degreeVec(10.782172325201143F, -8.910065241883682F, -4.455032620941841F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4500000000000004F, KeyframeAnimations.degreeVec(7.730047501302256F, -9.876883405951379F, -4.938441702975689F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5500000000000005F, KeyframeAnimations.degreeVec(5.544967379058152F, -9.876883405951375F, -4.9384417029756875F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6500000000000006F, KeyframeAnimations.degreeVec(5.061558297024314F, -8.910065241883672F, -4.455032620941836F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7500000000000007F, KeyframeAnimations.degreeVec(6.4644660940672765F, -7.071067811865465F, -3.5355339059327324F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8500000000000008F, KeyframeAnimations.degreeVec(9.217827674798865F, -4.539904997395446F, -2.269952498697723F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9500000000000008F, KeyframeAnimations.degreeVec(12.269952498697759F, -1.5643446504022849F, -0.7821723252011424F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0500000000000007F, KeyframeAnimations.degreeVec(14.455032620941848F, 1.5643446504023237F, 0.7821723252011619F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.150000000000001F, KeyframeAnimations.degreeVec(14.938441702975686F, 4.539904997395489F, 2.2699524986977444F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(3.535533905932737F, 7.071067811865467F, 3.5355339059327333F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.35F, KeyframeAnimations.degreeVec(0.782172325201153F, 8.910065241883677F, 4.4550326209418385F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.45F, KeyframeAnimations.degreeVec(-2.269952498697743F, 9.876883405951379F, 4.938441702975689F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5500000000000003F, KeyframeAnimations.degreeVec(-4.455032620941844F, 9.876883405951377F, 4.938441702975688F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6500000000000004F, KeyframeAnimations.degreeVec(-4.9384417029756875F, 8.910065241883675F, 4.455032620941838F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-3.5355339059327435F, 0.0F, -8.660254037844394F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.85F, KeyframeAnimations.degreeVec(-0.7821723252011624F, 0.0F, 9.945218953682732F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.95F, KeyframeAnimations.degreeVec(2.2699524986977266F, 0.0F, -7.431448254773931F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0500000000000003F, KeyframeAnimations.degreeVec(4.455032620941843F, 0.0F, 2.079116908177576F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1500000000000004F, KeyframeAnimations.degreeVec(4.9384417029756875F, 0.0F, 4.06736643075789F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2500000000000004F, KeyframeAnimations.degreeVec(3.535533905932718F, 0.0F, -8.660254037844325F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3500000000000005F, KeyframeAnimations.degreeVec(0.7821723252011279F, 0.0F, 9.945218953682746F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.4500000000000006F, KeyframeAnimations.degreeVec(-2.2699524986977417F, 0.0F, -7.431448254774024F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.5500000000000007F, KeyframeAnimations.degreeVec(-4.455032620941843F, 0.0F, 2.0791169081777103F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.650000000000001F, KeyframeAnimations.degreeVec(-4.9384417029756875F, 0.0F, 4.067366430757894F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.750000000000001F, KeyframeAnimations.degreeVec(-3.5355339059327315F, 0.0F, -8.660254037844327F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.850000000000001F, KeyframeAnimations.degreeVec(-0.7821723252011109F, 0.0F, 9.945218953682776F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.950000000000001F, KeyframeAnimations.degreeVec(2.2699524986977733F, 0.0F, -7.431448254774114F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-6.464466094067262F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_211(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.9411428382689055F, -8.660254037844386F, -4.330127018922193F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(2.687759621589752F, -6.691306063588582F, -3.345653031794291F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(6.290029259590679F, -4.0673664307580015F, -2.0336832153790008F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(7.489721510659304F, -1.0452846326765335F, -0.5226423163382667F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(7.244850090281963F, -0.0010471975492826696F, -0.0005235987746413348F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4333F, KeyframeAnimations.degreeVec(4.721123567367441F, 3.0891739827526274F, 1.5445869913763137F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5333F, KeyframeAnimations.degreeVec(0.39408830680671475F, 5.877005290081962F, 2.938502645040981F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6333F, KeyframeAnimations.degreeVec(-4.083475292385285F, 8.08955437211445F, 4.044777186057225F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7333F, KeyframeAnimations.degreeVec(-7.001290122106518F, 9.51024150896483F, 4.755120754482415F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8333F, KeyframeAnimations.degreeVec(2.7551499097180363F, 9.999999945168865F, 4.999999972584432F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9333F, KeyframeAnimations.degreeVec(5.278876432632559F, 9.510888712643222F, 4.755444356321611F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0333F, KeyframeAnimations.degreeVec(9.605911693193294F, 8.090785426665855F, 4.0453927133329275F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1333000000000002F, KeyframeAnimations.degreeVec(14.083475292385291F, 5.8786996913096345F, 2.9393498456548173F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2333000000000003F, KeyframeAnimations.degreeVec(17.00129012210652F, 3.0911658708588092F, 1.5455829354294046F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3333000000000004F, KeyframeAnimations.degreeVec(17.244850090281957F, 0.001047197549276684F, 0.000523598774638342F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4333000000000005F, KeyframeAnimations.degreeVec(14.721123567367428F, -3.089173982752642F, -1.544586991376321F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5333000000000006F, KeyframeAnimations.degreeVec(10.394088306806694F, -5.87700529008197F, -2.938502645040985F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6333000000000006F, KeyframeAnimations.degreeVec(5.9165247076146885F, -8.089554372114463F, -4.044777186057232F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7333000000000007F, KeyframeAnimations.degreeVec(2.9987098778934715F, -9.510241508964839F, -4.755120754482419F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333000000000008F, KeyframeAnimations.degreeVec(2.755149909718046F, -9.999999945168865F, -4.999999972584432F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.933300000000001F, KeyframeAnimations.degreeVec(5.278876432632593F, -9.510888712643217F, -4.7554443563216084F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.033300000000001F, KeyframeAnimations.degreeVec(9.605911693193333F, -8.09078542666584F, -4.04539271333292F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.133300000000001F, KeyframeAnimations.degreeVec(14.083475292385323F, -5.87869969130961F, -2.939349845654805F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.233300000000001F, KeyframeAnimations.degreeVec(17.001290122106532F, -3.0911658708587852F, -1.5455829354293926F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(7.244443697168008F, -2.588190451025207F, -1.2940952255126035F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.35F, KeyframeAnimations.degreeVec(7.001853198729014F, 0.5233595624294388F, 0.2616797812147194F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.45F, KeyframeAnimations.degreeVec(4.084792762612694F, 3.5836794954530116F, 1.7918397477265058F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5500000000000003F, KeyframeAnimations.degreeVec(-0.3925196718220897F, 6.293203910498382F, 3.146601955249191F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6500000000000004F, KeyframeAnimations.degreeVec(-4.7199029328738F, 8.386705679454245F, 4.1933528397271225F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-7.244443697168012F, 0.0F, -8.66025403784435F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.85F, KeyframeAnimations.degreeVec(-7.001853198729014F, 0.0F, 4.067366430757934F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.95F, KeyframeAnimations.degreeVec(-4.084792762612706F, 0.0F, 2.0791169081776673F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0500000000000003F, KeyframeAnimations.degreeVec(0.3925196718220754F, 0.0F, -7.4314482547739935F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1500000000000004F, KeyframeAnimations.degreeVec(4.719902932873799F, 0.0F, 9.945218953682726F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2500000000000004F, KeyframeAnimations.degreeVec(7.244443697168018F, 0.0F, -8.660254037844417F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3500000000000005F, KeyframeAnimations.degreeVec(7.0018531987290045F, 0.0F, 4.067366430758059F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.4500000000000006F, KeyframeAnimations.degreeVec(4.084792762612684F, 0.0F, 2.079116908177533F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.5500000000000007F, KeyframeAnimations.degreeVec(-0.3925196718221011F, 0.0F, -7.431448254773807F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.650000000000001F, KeyframeAnimations.degreeVec(-4.719902932873798F, 0.0F, 9.945218953682712F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.750000000000001F, KeyframeAnimations.degreeVec(-7.244443697168018F, 0.0F, -8.660254037844416F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.850000000000001F, KeyframeAnimations.degreeVec(-7.001853198728987F, 0.0F, 4.067366430758314F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.950000000000001F, KeyframeAnimations.degreeVec(-4.084792762612662F, 0.0F, 2.0791169081772596F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-1.9411428382689235F, -8.66025403784439F, -4.330127018922195F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_212(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-1.3376523268769667F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-2.5713552448333115F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-14.071192724081367F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-19.94478023340026F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-12.075019470808071F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-1.3376523268769631F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-2.5713552448333328F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-14.071192724081413F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-19.944780233400248F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-12.075019470808021F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-1.3376523268769276F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-2.571355244833356F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8333F, KeyframeAnimations.degreeVec(-9.995811209917692F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9333F, KeyframeAnimations.degreeVec(-19.509269921270118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0333F, KeyframeAnimations.degreeVec(-15.881240809624241F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1333F, KeyframeAnimations.degreeVec(-4.125536795100615F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2333000000000003F, KeyframeAnimations.degreeVec(-0.48814126408728953F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_213(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_214(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.755705045849503F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.021130325903F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.021130325903055F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.755705045849647F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.755705045849282F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.021130325903005F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.02113032590314F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.755705045849638F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.75570504584883F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.02113032590283F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.021130325903314F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.75570504585009F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_215(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5417F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-9.329079441520381F, 0.0F, 52.16453972076019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7666999999999999F, KeyframeAnimations.degreeVec(-3.95839300962699F, 0.0F, 49.479196504813494F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8666999999999999F, KeyframeAnimations.degreeVec(-0.02717203550962033F, 0.0F, 47.51358601775481F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9666999999999999F, KeyframeAnimations.degreeVec(-2.968230288111991F, 0.0F, 48.984115144056F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0667F, KeyframeAnimations.degreeVec(-8.717125225231015F, 0.0F, 51.85856261261551F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-9.329079441520378F, 0.0F, 52.16453972076019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2667000000000002F, KeyframeAnimations.degreeVec(-3.958393009626983F, 0.0F, 49.479196504813494F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3667000000000002F, KeyframeAnimations.degreeVec(-0.027172035509616776F, 0.0F, 47.51358601775481F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4667000000000003F, KeyframeAnimations.degreeVec(-2.9682302881120224F, 0.0F, 48.98411514405601F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5667000000000004F, KeyframeAnimations.degreeVec(-8.717125225231031F, 0.0F, 51.858562612615515F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6667000000000005F, KeyframeAnimations.degreeVec(-9.329079441520364F, 0.0F, 52.16453972076018F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7667000000000006F, KeyframeAnimations.degreeVec(-3.958393009626967F, 0.0F, 49.47919650481348F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8667000000000007F, KeyframeAnimations.degreeVec(-0.027172035509615F, 0.0F, 47.513586017754804F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9667000000000008F, KeyframeAnimations.degreeVec(-2.9682302881120375F, 0.0F, 48.98411514405602F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-4.999999999999995F, 0.0F, 50.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(-9.755282581475766F, 0.0F, 52.377641290737884F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(-7.938926261462356F, 0.0F, 51.46946313073118F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000003F, KeyframeAnimations.degreeVec(-2.0610737385376243F, 0.0F, 48.530536869268815F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.4000000000000004F, KeyframeAnimations.degreeVec(-0.24471741852423534F, 0.0F, 47.622358709262116F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.755705045849503F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.021130325903F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.021130325903055F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.755705045849647F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.755705045849282F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.021130325903005F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.02113032590314F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.755705045849638F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -11.75570504584883F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 19.02113032590283F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -19.021130325903314F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 11.75570504585009F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_216(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_217(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(8.530536869268817F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(8.530536869268817F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(11.469463130731182F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(11.469463130731185F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(10.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(8.53053686926882F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(8.530536869268817F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(10.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(11.469463130731185F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(11.469463130731173F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(9.999999999999993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(8.530536869268811F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(7.622358709262114F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(7.622358709262119F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(8.53053686926883F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(10.000000000000004F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(7.622358709262117F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(8.530536869268829F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(11.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(9.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(7.622358709262112F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(8.530536869268829F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(11.469463130731194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(9.999999999999986F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(7.622358709262101F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(8.530536869268857F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(11.469463130731222F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(12.37764129073787F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_218(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, -0.14694631307311828F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, -0.1469463130731183F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, 0.14694631307311826F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, 0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, 0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, 0.1469463130731185F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, -0.14694631307311803F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311834F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, 0.14694631307311856F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, 0.2377641290737885F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, 0.23776412907378802F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, 0.14694631307311729F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.1469463130731189F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.23776412907378863F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.23776412907378816F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311695F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, -0.2377641290737883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, -0.14694631307311712F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, 0.146946313073118F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.23776412907378883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.14694631307311717F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, 0.1469463130731194F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, -0.2377641290737899F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311434F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, 0.14694631307312223F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, 0.23776412907378688F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_219(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(11.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(11.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(8.530536869268818F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(7.622358709262116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(8.530536869268815F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(9.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(11.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(11.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(9.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(8.530536869268815F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(7.622358709262115F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(7.6223587092621194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(8.530536869268827F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(10.000000000000007F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(11.469463130731189F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(12.377641290737886F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(12.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(11.46946313073117F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(9.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(12.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(11.469463130731171F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(8.53053686926882F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(7.62235870926212F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(10.000000000000014F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(12.377641290737888F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(11.469463130731171F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(8.530536869268806F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(7.62235870926212F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(10.000000000000014F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(12.377641290737898F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(11.469463130731143F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(8.530536869268778F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(7.622358709262131F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_220(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, -0.32366442431225806F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, -0.21468304511145397F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, -0.21468304511145397F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, -0.32366442431225806F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.49999999999999994F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, -0.6763355756877419F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, -0.785316954888546F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, -0.7853169548885461F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, -0.6763355756877422F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, -0.5000000000000003F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, -0.3236644243122584F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, -0.21468304511145397F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -0.21468304511145392F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, -0.323664424312258F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, -0.5000000000000004F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, -0.6763355756877423F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, -0.7853169548885461F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, -0.7853169548885457F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, -0.6763355756877407F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.49999999999999906F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.32366442431225734F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.21468304511145364F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.2146830451114542F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.32366442431225967F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, -0.5000000000000003F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, -0.21468304511145403F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, -0.3236644243122595F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, -0.6763355756877416F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, -0.7853169548885455F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.49999999999999833F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.21468304511145342F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.3236644243122594F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.6763355756877433F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.7853169548885455F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, -0.4999999999999984F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, -0.21468304511145214F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, -0.32366442431226283F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, -0.6763355756877467F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, -0.7853169548885442F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_221(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_222(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-1.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-1.4694631307311832F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(1.4694631307311825F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(1.4694631307311852F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(-1.4694631307311803F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(-2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(-1.4694631307311834F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(1.4694631307311856F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(2.377641290737885F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(2.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(1.4694631307311727F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(-1.469463130731189F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(-2.3776412907378863F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(-2.3776412907378814F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(-1.4694631307311696F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(-2.377641290737883F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(-1.4694631307311712F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(1.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(-2.377641290737888F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(-1.4694631307311719F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(1.469463130731194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(-2.377641290737899F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(-1.4694631307311434F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(1.4694631307312223F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(2.377641290737869F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_223(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, -0.14694631307311828F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, -0.1469463130731183F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, 0.14694631307311826F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, 0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, 0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, 0.1469463130731185F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, -0.14694631307311803F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, -0.23776412907378838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, -0.2377641290737884F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311834F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, 0.14694631307311856F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, 0.2377641290737885F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, 0.23776412907378802F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, 0.14694631307311729F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.1469463130731189F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.23776412907378863F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.23776412907378816F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311695F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, -0.2377641290737883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, -0.14694631307311712F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, 0.146946313073118F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, -0.23776412907378883F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, -0.14694631307311717F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, 0.1469463130731194F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, 0.23776412907378797F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, -0.2377641290737899F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, -0.14694631307311434F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, 0.14694631307312223F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, 0.23776412907378688F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_224(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(1.469463130731183F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(1.4694631307311832F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-1.4694631307311825F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-1.4694631307311852F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.degreeVec(1.4694631307311803F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(2.3776412907378837F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(2.377641290737884F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.degreeVec(1.4694631307311834F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.degreeVec(-1.4694631307311856F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.degreeVec(-2.377641290737885F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.degreeVec(-2.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.degreeVec(-1.4694631307311727F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.degreeVec(1.469463130731189F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.degreeVec(2.3776412907378863F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.degreeVec(2.3776412907378814F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.degreeVec(1.4694631307311696F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(2.377641290737883F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.degreeVec(1.4694631307311712F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.degreeVec(-1.46946313073118F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.degreeVec(-2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.degreeVec(2.377641290737888F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.degreeVec(1.4694631307311719F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.degreeVec(-1.469463130731194F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.degreeVec(-2.3776412907378797F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.degreeVec(2.377641290737899F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.degreeVec(1.4694631307311434F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.degreeVec(-1.4694631307312223F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.degreeVec(-2.377641290737869F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_225(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0.0F, 0.07633557568774194F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.posVec(0.0F, 0.18531695488854602F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.posVec(0.0F, 0.18531695488854602F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.posVec(0.0F, 0.07633557568774196F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.09999999999999996F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0.0F, -0.2763355756877419F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.posVec(0.0F, -0.385316954888546F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.posVec(0.0F, -0.3853169548885461F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.posVec(0.0F, -0.2763355756877422F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9999999999999999F, KeyframeAnimations.posVec(0.0F, -0.10000000000000034F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0999999999999999F, KeyframeAnimations.posVec(0.0F, 0.07633557568774163F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0.0F, 0.18531695488854602F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3F, KeyframeAnimations.posVec(0.0F, 0.18531695488854608F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000001F, KeyframeAnimations.posVec(0.0F, 0.07633557568774199F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5000000000000002F, KeyframeAnimations.posVec(0.0F, -0.10000000000000042F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6000000000000003F, KeyframeAnimations.posVec(0.0F, -0.27633557568774225F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000004F, KeyframeAnimations.posVec(0.0F, -0.3853169548885462F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000005F, KeyframeAnimations.posVec(0.0F, -0.38531695488854567F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000006F, KeyframeAnimations.posVec(0.0F, -0.27633557568774075F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.09999999999999909F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.1000000000000005F, KeyframeAnimations.posVec(0.0F, 0.07633557568774266F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.2000000000000006F, KeyframeAnimations.posVec(0.0F, 0.18531695488854635F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.3000000000000007F, KeyframeAnimations.posVec(0.0F, 0.1853169548885458F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.400000000000001F, KeyframeAnimations.posVec(0.0F, 0.07633557568774033F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0.0F, -0.10000000000000037F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.6F, KeyframeAnimations.posVec(0.0F, 0.18531695488854596F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.7F, KeyframeAnimations.posVec(0.0F, 0.07633557568774052F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.8000000000000003F, KeyframeAnimations.posVec(0.0F, -0.2763355756877416F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.9000000000000004F, KeyframeAnimations.posVec(0.0F, -0.38531695488854556F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.0000000000000004F, KeyframeAnimations.posVec(0.0F, -0.09999999999999831F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.1000000000000005F, KeyframeAnimations.posVec(0.0F, 0.18531695488854658F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.2000000000000006F, KeyframeAnimations.posVec(0.0F, 0.0763355756877406F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.3000000000000007F, KeyframeAnimations.posVec(0.0F, -0.27633557568774325F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.400000000000001F, KeyframeAnimations.posVec(0.0F, -0.38531695488854556F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.500000000000001F, KeyframeAnimations.posVec(0.0F, -0.09999999999999838F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.600000000000001F, KeyframeAnimations.posVec(0.0F, 0.18531695488854785F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.700000000000001F, KeyframeAnimations.posVec(0.0F, 0.07633557568773719F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.800000000000001F, KeyframeAnimations.posVec(0.0F, -0.2763355756877467F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(3.9000000000000012F, KeyframeAnimations.posVec(0.0F, -0.3853169548885442F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_226(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_227(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPREEN_228(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, -75.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, -75.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addIDLE0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE7(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE9(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE11(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE17(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE23(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addIDLE24(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 4.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.330127019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(4.122147477075268F, 0.0F, -0.42515556247576747F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(0.48943483704846535F, 0.0F, 1.3912007575376335F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(0.48943483704846535F, 0.0F, 7.269053280462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(4.122147477075267F, 0.0F, 9.085409600475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(9.999999999999998F, 0.0F, 4.330127019000001F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(15.87785252292473F, 0.0F, -0.42515556247576747F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(19.510565162951536F, 0.0F, 1.391200757537633F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(19.510565162951536F, 0.0F, 7.269053280462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(15.87785252292474F, 0.0F, 9.08540960047577F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 1.08253F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-7.834936491F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(3.920768554849464F, 0.0F, 4.755282581475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(11.186193834903069F, 0.0F, 2.9389262614623664F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(11.186193834903069F, 0.0F, -2.938926261462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(3.9207685548494657F, 0.0F, -4.755282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-7.834936490999997F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-19.59064153684946F, 0.0F, 4.755282581475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-26.85606681690307F, 0.0F, 2.938926261462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-26.856066816903073F, 0.0F, -2.938926261462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-19.590641536849482F, 0.0F, -4.755282581475772F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-17.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.330127019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-8.134732861516003F, 0.0F, -0.6144028916130293F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-14.862896509547882F, 0.0F, 0.6424824578413668F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-19.021130325903073F, 0.0F, -1.3912007575376357F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-19.890437907365467F, 0.0F, -5.369685473088795F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-17.320508075688775F, 0.0F, -8.660254037922192F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-11.755705045849465F, 0.0F, -9.085409600475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-4.158233816355194F, 0.0F, -6.363810234379004F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(4.158233816355182F, 0.0F, -2.2964438036210013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(11.755705045849446F, 0.0F, 0.4251555624757648F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 100.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, 28.531695488854627F, 60.72949016875161F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, -17.63355756877414F, 45.72949016875154F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, -30.0F, 69.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 9.27050983124841F, 98.53169548885461F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248432F, 52.36644243122586F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248443F, 52.36644243122579F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, -9.270509831248493F, 98.53169548885457F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(2.16506F, 15.0F, 30.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START7(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -15.000000000000014F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 29.344428022014164F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.135853898029558F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.98076211353316F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -6.237350724532777F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 29.83565686104821F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.202099292274054F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -22.294344764321938F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -100.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, -28.531695488854627F, -60.72949016875161F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, 17.63355756877414F, -45.72949016875154F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 30.0F, -69.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, -9.27050983124841F, -98.53169548885461F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248432F, -52.36644243122586F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248443F, -52.36644243122579F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 9.270509831248493F, -98.53169548885457F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(2.16506F, -15.0F, -30.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START9(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 15.000000000000014F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -29.344428022014164F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.135853898029558F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.98076211353316F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 6.237350724532777F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -29.83565686104821F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.202099292274054F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 22.294344764321938F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.464466094F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(0.9669821607739415F, 5.877852522924732F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(3.4807528596827337F, 9.510565162951535F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-0.5866135710752713F, 9.510565162951535F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-8.543583002177591F, 5.877852522924733F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-15.124720131844384F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-15.975031256951535F, -5.87785252292473F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-10.53183252475801F, -9.510565162951535F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-2.3970996632420025F, -9.510565162951536F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(3.0460990689515297F, -5.877852522924741F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-3.23223F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START11(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-1.941142838F, -8.660254037844386F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(3.9367096849247316F, -4.0673664307580015F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(7.569422324951534F, 2.079116908177593F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(7.569422324951534F, 7.431448254773945F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(3.9367096849247325F, 9.945218953682733F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-1.9411428379999986F, 8.660254037844387F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-7.81899536092473F, 4.067366430758004F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-11.451708000951534F, -2.0791169081775864F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-11.451708000951536F, -7.43144825477394F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-7.818995360924741F, -9.945218953682732F, -4.33013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-20.64705F, -8.660254037844386F, -2.16506F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(45.0F, -5.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(50.0F, -5.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(80.0F, -5.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.posVec(0.0F, -1.0F, -2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.posVec(0.0F, -3.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.75F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-70.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-50.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-85.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START17(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(55.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(50.0F, 5.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(80.0F, 5.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -2.0F, -2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -1.75F, -2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -1.75F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -3.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.75F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-70.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-50.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-85.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START23(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START24(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START25(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_START26(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT7(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT9(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT11(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT17(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT23(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT24(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT25(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT26(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 4.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 3.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 1.082531755F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(28.816778784387097F, 0.0F, -3.6727508264757676F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(34.265847744427305F, 0.0F, -1.8563945064623664F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(34.265847744427305F, 0.0F, 4.021458016462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(28.816778784387097F, 0.0F, 5.837814336475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(20.000000000000004F, 0.0F, 1.0825317550000013F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(11.183221215612905F, 0.0F, -3.6727508264757676F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(5.734152255572697F, 0.0F, -1.8563945064623668F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(5.734152255572695F, 0.0F, 4.021458016462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(11.183221215612889F, 0.0F, 5.8378143364757715F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-17.834936491F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-25.969669352516004F, 0.0F, 3.7157241273869706F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-32.69783300054788F, 0.0F, 4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-36.85606681690307F, 0.0F, 2.938926261462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-37.72537439836547F, 0.0F, -1.0395584540887954F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-35.15544456668877F, 0.0F, -4.330127018922192F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-29.590641536849468F, 0.0F, -4.755282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-21.993170307355193F, 0.0F, -2.0336832153790048F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-13.676702674644819F, 0.0F, 2.0336832153789985F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-6.079231445150555F, 0.0F, 4.755282581475765F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.330127019F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(11.755705045849464F, 0.0F, -9.085409600475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(19.02113032590307F, 0.0F, -7.269053280462366F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(19.02113032590307F, 0.0F, -1.391200757537633F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(11.755705045849465F, 0.0F, 0.42515556247576836F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.330127018999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-11.75570504584946F, 0.0F, -9.085409600475767F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-19.02113032590307F, 0.0F, -7.269053280462367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-19.021130325903073F, 0.0F, -1.3912007575376357F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-11.755705045849481F, 0.0F, 0.4251555624757719F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 15.0F, 30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 100.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, 28.531695488854627F, 60.72949016875161F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, -17.63355756877414F, 45.72949016875154F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, -30.0F, 69.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 9.27050983124841F, 98.53169548885461F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248432F, 52.36644243122586F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248443F, 52.36644243122579F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, -9.270509831248493F, 98.53169548885457F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END7(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -15.000000000000014F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 29.344428022014164F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -3.135853898029558F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.98076211353316F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -6.237350724532777F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 29.83565686104821F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.202099292274054F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -22.294344764321938F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, -15.0F, -30.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -100.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, -28.531695488854627F, -60.72949016875161F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, 17.63355756877414F, -45.72949016875154F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 30.0F, -69.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, -9.27050983124841F, -98.53169548885461F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248432F, -52.36644243122586F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248443F, -52.36644243122579F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 9.270509831248493F, -98.53169548885457F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END9(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 15.000000000000014F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -29.344428022014164F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 3.135853898029558F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.98076211353316F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 6.237350724532777F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -29.83565686104821F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.202099292274054F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 22.294344764321938F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-3.232233047F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-14.379405429160911F, 5.877852522924732F, 4.972609476841367F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-18.1500614775241F, 9.510565162951535F, -1.0395584540887954F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-12.04901183138709F, 9.510565162951535F, -4.755282581475766F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-0.11355768473361394F, 5.877852522924733F, 2.0336832153789985F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(9.758148009766577F, 0.0F, 4.330127018922195F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(11.033614697427305F, -5.87785252292473F, -2.938926261462364F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(2.868816599137014F, -9.510565162951535F, -3.7157241273869768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-9.333282693136995F, -9.510565162951536F, 3.7157241273869674F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-17.498080791427295F, -5.877852522924741F, 2.9389262614623823F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-6.46447F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END11(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.647047613F, -8.660254037844386F, -2.165063509F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-32.402752658849465F, -4.0673664307580015F, 2.5902190724757674F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-39.66817793890307F, 2.079116908177593F, 0.7738627524623665F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.30000000000000004F, KeyframeAnimations.degreeVec(-39.66817793890307F, 7.431448254773945F, -5.103989770462366F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(-32.402752658849465F, 9.945218953682733F, -6.920346090475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.647047613000005F, 8.660254037844387F, -2.165063509000001F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-8.891342567150541F, 4.067366430758004F, 2.5902190724757674F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-1.6259172870969323F, -2.0791169081775864F, 0.7738627524623669F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(-1.6259172870969287F, -7.43144825477394F, -5.1039897704623645F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(-8.89134256715052F, -9.945218953682732F, -6.920346090475771F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-1.94114F, -8.660254037844386F, -4.33013F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(80.0F, -5.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(45.0F, -5.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(35.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.posVec(0.0F, -2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -1.75F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(10.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.posVec(0.0F, -3.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -2.9F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-85.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-70.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END17(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(80.0F, 5.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(60.0F, 5.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(35.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(30.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, 0.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(17.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -3.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -2.6F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-85.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-85.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-80.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-50.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END23(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END24(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END25(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSIT_END26(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP3(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP5(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP6(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP7(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP8(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP9(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP10(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP11(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP12(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP13(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP18(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP23(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP24(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP25(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP26(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP27(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSLEEP28(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK7(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK9(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK11(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addWALK12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(10.0F, -5.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(40.0F, -5.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(35.0F, -5.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(45.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(10.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.5F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(10.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(5.0F, 0.0F, -7.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-5.0F, 7.5F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -1.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.degreeVec(-45.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(35.0F, 5.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0833F, KeyframeAnimations.degreeVec(45.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.degreeVec(10.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(40.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(35.0F, 5.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0833F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.5F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-5.0F, -7.5F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0833F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 7.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-5.0F, -7.5F, 2.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0833F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -1.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0833F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(30.0F, 0.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(-45.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addWALK23(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8333F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN4(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN7(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN8(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN9(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN10(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(10.0F, -5.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2292F, KeyframeAnimations.degreeVec(40.0F, -5.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(45.0F, -5.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2708F, KeyframeAnimations.degreeVec(45.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(10.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN11(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2292F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2708F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.posVec(0.0F, 0.5F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-50.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(10.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2292F, KeyframeAnimations.degreeVec(5.0F, 0.0F, -7.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-5.0F, 7.5F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2708F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-50.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2292F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2708F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3542F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.posVec(0.0F, 1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2292F, KeyframeAnimations.degreeVec(-45.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2708F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN16(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(45.0F, 5.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0208F, KeyframeAnimations.degreeVec(45.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(10.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4792F, KeyframeAnimations.degreeVec(40.0F, 5.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(45.0F, 5.0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN17(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0208F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.posVec(0.0F, 0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.posVec(0.0F, 0.5F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4792F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-5.0F, -7.5F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0208F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-50.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4792F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 7.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-5.0F, -7.5F, 2.5F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0208F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0417F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.posVec(0.0F, -1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1042F, KeyframeAnimations.posVec(0.0F, 0.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.posVec(0.0F, 1.0F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.posVec(0.0F, -1.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4792F, KeyframeAnimations.posVec(0.0F, -1.5F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0208F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(30.0F, 0.0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4792F, KeyframeAnimations.degreeVec(-45.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1458F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3958F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addRUN22(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addRUN23(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM2(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM3(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM4(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM5(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM7(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM9(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM11(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM16(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM18(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM19(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addSWIM23(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP2(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP4(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP5(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP7(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP8(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP9(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP10(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP11(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP12(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP13(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP14(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP15(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP16(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP18(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP19(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP20(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_claw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addJUMP23(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addPOKE_10(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 60.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(60.0F, 0.0F, 40.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(30.0F, 15.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_11(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1944F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3194F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_hand_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_20(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -60.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(60.0F, 0.0F, -40.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(30.0F, -15.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_21(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_22(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1944F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3194F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_23(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_hand_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_30(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(35.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_31(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_32(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addPOKE_33(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2222F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3889F, KeyframeAnimations.degreeVec(-35.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE0(AnimationDefinition.Builder builder) {
        builder.addAnimation("head_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE1(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-70.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addBITE2(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2_overlay", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5417F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE3(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5417F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE4(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE5(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 60.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(60.0F, 0.0F, 70.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(30.0F, 15.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE6(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE7(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -60.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(60.0F, 0.0F, -70.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(30.0F, -15.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE8(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE9(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addBITE10(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2_overlay", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083F, KeyframeAnimations.degreeVec(-15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK0(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7917F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0.0F, 10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(0.0F, -10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0417F, KeyframeAnimations.degreeVec(0.0F, 10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK1(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1042F, KeyframeAnimations.posVec(0.0F, -0.25F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083F, KeyframeAnimations.posVec(0.0F, 0.0F, 4.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.posVec(0.0F, -0.5F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7917F, KeyframeAnimations.posVec(0.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8542F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9167F, KeyframeAnimations.posVec(0.0F, 0.0F, -5.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9792F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK2(AnimationDefinition.Builder builder) {
        builder.addAnimation("body_main", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7917F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8542F, KeyframeAnimations.scaleVec(1.0F, 0.9F, 1.1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9167F, KeyframeAnimations.scaleVec(1.0F, 0.9F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9792F, KeyframeAnimations.scaleVec(1.0F, 0.9F, 1.1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0417F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK3(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4167F, KeyframeAnimations.degreeVec(-12.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(50.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8542F, KeyframeAnimations.degreeVec(52.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(27.5F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3958F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 4.33013F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK4(AnimationDefinition.Builder builder) {
        builder.addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2083F, KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4583F, KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.posVec(0.0F, -10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -11.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6667F, KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.21651F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK5(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(15.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6667F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7917F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-45.0F, -10.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(-40.0F, 10.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0417F, KeyframeAnimations.degreeVec(-20.0F, -10.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-7.83494F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK6(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK7(AnimationDefinition.Builder builder) {
        builder.addAnimation("neck2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK8(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4167F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.33013F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK9(AnimationDefinition.Builder builder) {
        builder.addAnimation("head", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4167F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK10(AnimationDefinition.Builder builder) {
        builder.addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-19.999999999999996F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(-22.37764129073788F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.44999999999999996F, KeyframeAnimations.degreeVec(-21.4694631307312F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5499999999999999F, KeyframeAnimations.degreeVec(-18.530536869268836F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6499999999999999F, KeyframeAnimations.degreeVec(-17.62235870926211F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7499999999999999F, KeyframeAnimations.degreeVec(-19.999999999999957F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8499999999999999F, KeyframeAnimations.degreeVec(-22.377641290737866F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.9499999999999998F, KeyframeAnimations.degreeVec(-21.46946313073123F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-29.999999999999993F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1F, KeyframeAnimations.degreeVec(-32.37764129073789F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2000000000000002F, KeyframeAnimations.degreeVec(-31.46946313073116F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addKICK11(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, -20.0F, 120.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, -30.0F, 89.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 9.27050983124841F, 137.55282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248432F, 60.61073738537644F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248443F, 60.610737385376325F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, -9.270509831248493F, 137.55282581475763F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 30.0F, 90.00000000000004F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.0F, -9.27050983124855F, 42.44717418524236F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2000000000000002F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248408F, 119.38926261462376F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3000000000000003F, KeyframeAnimations.degreeVec(0.0F, 24.27050983124856F, 119.38926261462326F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000004F, KeyframeAnimations.degreeVec(0.0F, 9.2705098312482F, 42.44717418524223F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, -30.0F, 89.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, -24.27050983124843F, 119.38926261462365F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, -9.270509831248384F, 137.55282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 9.27050983124851F, 137.55282581475765F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248443F, 119.3892626146236F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, 10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addKICK12(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.98076211353316F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -6.237350724532777F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 29.83565686104821F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.202099292274054F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -22.294344764321938F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.980762113533185F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 6.237350724532631F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -29.835656861048196F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.202099292274239F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 22.294344764321732F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 4.01923788646684F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.16434313895179997F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 7.705655235678211F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 23.762649275467222F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 42.202099292274006F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addKICK13(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_hand", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK14(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0.0F, 20.0F, -120.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 30.0F, -89.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, -9.27050983124841F, -137.55282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248432F, -60.61073738537644F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248443F, -60.610737385376325F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 9.270509831248493F, -137.55282581475763F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, -30.0F, -90.00000000000004F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.0F, 9.27050983124855F, -42.44717418524236F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2000000000000002F, KeyframeAnimations.degreeVec(0.0F, 24.270509831248408F, -119.38926261462376F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3000000000000003F, KeyframeAnimations.degreeVec(0.0F, -24.27050983124856F, -119.38926261462326F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000004F, KeyframeAnimations.degreeVec(0.0F, -9.2705098312482F, -42.44717418524223F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 30.0F, -89.99999999999999F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 24.27050983124843F, -119.38926261462365F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 9.270509831248384F, -137.55282581475768F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, -9.27050983124851F, -137.55282581475765F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, -24.270509831248443F, -119.3892626146236F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(2.16506F, 0.0F, -10.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addKICK15(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_arm2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 25.98076211353316F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 6.237350724532777F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -29.83565686104821F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.7999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.202099292274054F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(0.8999999999999999F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 22.294344764321938F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -25.980762113533185F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.1F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -6.237350724532631F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.2000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 29.835656861048196F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.3000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.202099292274239F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.4000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -22.294344764321732F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -4.01923788646684F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -0.16434313895179997F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.7000000000000002F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -7.705655235678211F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.8000000000000003F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -23.762649275467222F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(1.9000000000000004F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -42.202099292274006F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addKICK16(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.46447F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-17.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-31.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(-36.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.degreeVec(3.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.46447F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK17(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)));
    }
    private static void addKICK18(AnimationDefinition.Builder builder) {
        builder.addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-6.46447F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0833F, KeyframeAnimations.degreeVec(-6.46447F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-17.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5833F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7708F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8958F, KeyframeAnimations.degreeVec(-30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1667F, KeyframeAnimations.degreeVec(3.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5833F, KeyframeAnimations.degreeVec(-5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-6.46447F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK19(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(30.0F, -10.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(30.0F, -10.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-10.0F, -10.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(30.0F, -10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(40.0F, -10.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(80.0F, -10.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.degreeVec(60.0F, 0.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(30.0F, -10.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK20(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, 1.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 2.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.5F, -2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0.0F, -9.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -11.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0.0F, -12.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, -10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.posVec(0.0F, -7.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK21(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK22(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -1.6F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -2.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0.0F, -2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.posVec(0.0F, 2.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0.0F, -2.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, -0.5F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK23(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-100.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-100.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0F, KeyframeAnimations.degreeVec(-120.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.degreeVec(-150.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK24(AnimationDefinition.Builder builder) {
        builder.addAnimation("left_claw", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0208F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.scaleVec(1.0F, 2.0F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1458F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK25(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(30.0F, 10.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(30.0F, 10.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-10.0F, 10.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(30.0F, 10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(40.0F, 10.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(80.0F, 10.0F, -10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(50.0F, 0.0F, 10.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0.0F, 10.0F, -15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK26(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg1", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, 1.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, 2.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, -0.5F, -2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0.0F, -9.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -12.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0.0F, -10.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.posVec(0.0F, -11.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0833F, KeyframeAnimations.posVec(0.0F, -7.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0.0F, 2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK27(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-40.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(30.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK28(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg2", new AnimationChannel(AnimationChannel.Targets.POSITION, new Keyframe(0.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.posVec(0.0F, -1.6F, -0.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.posVec(0.0F, -2.5F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0.0F, 1.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0.0F, -2.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0.0F, 2.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.posVec(0.0F, 0.0F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0.0F, -1.7F, -1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.posVec(0.0F, -0.1F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK29(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_leg3", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1667F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3333F, KeyframeAnimations.degreeVec(-20.0F, 0.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-100.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-100.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-120.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9583F, KeyframeAnimations.degreeVec(-120.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 15.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
    private static void addKICK30(AnimationDefinition.Builder builder) {
        builder.addAnimation("right_claw", new AnimationChannel(AnimationChannel.Targets.SCALE, new Keyframe(0.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.scaleVec(1.0F, 2.0F, 2.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0F, KeyframeAnimations.scaleVec(1.0F, 1.0F, 1.0F), AnimationChannel.Interpolations.CATMULLROM)));
    }
}
