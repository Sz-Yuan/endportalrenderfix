package kite.endportalrenderfix.mixin;

import kite.endportalrenderfix.config.ModConfig;
import net.minecraft.block.entity.EndPortalBlockEntity;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.entity.EndPortalBlockEntityRenderer;
import net.minecraft.util.math.Direction;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(EndPortalBlockEntityRenderer.class)
public abstract class MixinEndPortalBlockEntityRenderer {

    @Shadow
    protected abstract void renderSide(
            EndPortalBlockEntity entity,
            Matrix4f model,
            VertexConsumer vertices,
            float x1, float x2,
            float y1, float y2,
            float z1, float z2, float z3, float z4,
            Direction side
    );

    @Inject(
            method = "renderSides",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/block/entity/EndPortalBlockEntityRenderer;renderSide(Lnet/minecraft/block/entity/EndPortalBlockEntity;Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;FFFFFFFFLnet/minecraft/util/math/Direction;)V",
                    ordinal = 0
            ),
            locals = LocalCapture.CAPTURE_FAILHARD,
            cancellable = true
    )
    private void onRenderSides(
            EndPortalBlockEntity entity,
            Matrix4f matrix,
            VertexConsumer vertexConsumer,
            CallbackInfo ci,
            float f,
            float g
    ) {
        // 仅当配置启用时才应用修复
        if (ModConfig.getInstance().enable) {
            renderSide(entity, matrix, vertexConsumer, 0.0F, 1.0F, f, g, 1.0F, 1.0F, 1.0F, 1.0F, Direction.SOUTH);
            renderSide(entity, matrix, vertexConsumer, 0.0F, 1.0F, g, f, 0.0F, 0.0F, 0.0F, 0.0F, Direction.NORTH);
            renderSide(entity, matrix, vertexConsumer, 1.0F, 1.0F, g, f, 0.0F, 1.0F, 1.0F, 0.0F, Direction.EAST);
            renderSide(entity, matrix, vertexConsumer, 0.0F, 0.0F, f, g, 0.0F, 1.0F, 1.0F, 0.0F, Direction.WEST);
            renderSide(entity, matrix, vertexConsumer, 0.0F, 1.0F, g, g, 1.0F, 1.0F, 0.0F, 0.0F, Direction.UP);
            renderSide(entity, matrix, vertexConsumer, 0.0F, 1.0F, f, f, 0.0F, 0.0F, 1.0F, 1.0F, Direction.DOWN);
            ci.cancel();
        }
    }
}