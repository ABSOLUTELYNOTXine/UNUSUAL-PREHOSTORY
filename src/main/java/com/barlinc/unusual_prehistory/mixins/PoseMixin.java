package com.barlinc.unusual_prehistory.mixins;

import com.barlinc.unusual_prehistory.entity.utils.UP3Poses;
import net.minecraft.world.entity.Pose;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Mixin(Pose.class)
public class PoseMixin {

    @Shadow
    @Mutable
    @Final
    private static Pose[] $VALUES;

    @Invoker("<init>")
    public static Pose unusualPrehistory2$newPose(String name, int id) {
        throw new AssertionError();
    }

    @Inject(method = "<clinit>", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/Pose;$VALUES:[Lnet/minecraft/world/entity/Pose;", shift = At.Shift.AFTER))
    private static void unusualPrehistory2$addCustomPose(CallbackInfo ci) {
        List<Pose> poses = new ArrayList<>(Arrays.asList($VALUES));
        Set<String> existingNames = new HashSet<>();
        for (Pose pose : poses) {
            existingNames.add(pose.name());
        }
        for (UP3Poses pose : UP3Poses.values()) {
            if (existingNames.add(pose.name())) {
                poses.add(unusualPrehistory2$newPose(pose.name(), poses.size()));
            }
        }
        $VALUES = poses.toArray(new Pose[0]);
    }
}