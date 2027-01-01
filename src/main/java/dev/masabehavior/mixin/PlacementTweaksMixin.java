package dev.masabehavior.mixin;

import tweakeroo.config.Configs;
import tweakeroo.config.Hotkeys;
import tweakeroo.tweaks.PlacementTweaks;
import malilib.util.position.PositionUtils.HitPart;
import net.minecraft.client.ClientPlayerInteractionManager;
import net.minecraft.client.entity.living.player.LocalClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.InteractionHand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PlacementTweaks.class, remap = false)
abstract class PlacementTweaksMixin {
    @Shadow(remap = false) private static boolean firstWasOffset;

    private static HitPart originalHitPart;
    private static Direction originalSide;
    private static Direction originalSideRotated;

    @Inject(method = "tryPlaceBlock", at = @At("HEAD"), remap = false)
    private static void rememberHitPart(
            ClientPlayerInteractionManager controller,
            LocalClientPlayerEntity player,
            ClientWorld world,
            BlockPos pos,
            Direction side,
            Direction sideRotated,
            float playerYaw,
            Vec3d hitVec,
            InteractionHand hand,
            HitPart hitPart,
            boolean firstClick,
            CallbackInfoReturnable<?> cir) {
        originalHitPart = hitPart;
        originalSide = side;
        originalSideRotated = sideRotated;
    }

    @ModifyVariable(
            method = "tryPlaceBlock",
            index = 7,
            at = @At(
                    value = "INVOKE",
                    target = "Ltweakeroo/tweaks/PlacementTweaks;handleFlexibleBlockPlacement(Lnet/minecraft/client/ClientPlayerInteractionManager;Lnet/minecraft/client/entity/living/player/LocalClientPlayerEntity;Lnet/minecraft/client/world/ClientWorld;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;FLnet/minecraft/util/math/Vec3d;Lnet/minecraft/world/InteractionHand;Lmalilib/util/position/PositionUtils$HitPart;)Lnet/minecraft/world/InteractionResult;"),
            remap = false)
    private static Vec3d alignHitVector(Vec3d hitVec) {
        double x = 0;
        double y = 0;
        double z = 0;

        if (Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_ADJACENT.getKeyBind().isKeyBindHeld()
                && originalHitPart != null && originalHitPart != HitPart.CENTER) {
            Direction adjacent = originalSideRotated.getOpposite();
            Direction back = originalSide.getOpposite();
            x += adjacent.getOffsetX() + back.getOffsetX();
            y += adjacent.getOffsetY() + back.getOffsetY();
            z += adjacent.getOffsetZ() + back.getOffsetZ();
        }

        boolean offset = Hotkeys.FLEXIBLE_BLOCK_PLACEMENT_OFFSET.getKeyBind().isKeyBindHeld()
                || (Configs.Generic.REMEMBER_FLEXIBLE.getBooleanValue() && firstWasOffset);
        if (offset) {
            Direction diagonal = originalSideRotated.getOpposite();
            x += diagonal.getOffsetX();
            y += diagonal.getOffsetY();
            z += diagonal.getOffsetZ();
        }

        return x == 0 && y == 0 && z == 0 ? hitVec : hitVec.add(x, y, z);
    }
}
