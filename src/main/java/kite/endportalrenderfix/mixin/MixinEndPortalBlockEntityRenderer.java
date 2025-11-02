package kite.endportalrenderfix.mixin;

import kite.endportalrenderfix.config.ModConfig;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.block.entity.AbstractEndPortalBlockEntityRenderer;
import net.minecraft.util.math.Direction;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.EnumSet;

@Mixin(AbstractEndPortalBlockEntityRenderer.class)
public abstract class MixinEndPortalBlockEntityRenderer  {

    @Shadow
    private void renderSide(
            EnumSet<Direction> sides,
            Matrix4f model,
            VertexConsumer vertices,
            float x1, float x2,
            float y1, float y2,
            float z1, float z2,
            float z3, float z4,
            Direction side
    ) {}

    @Inject(
            method = "renderSides",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/render/block/entity/AbstractEndPortalBlockEntityRenderer;renderSide(Ljava/util/EnumSet;Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;FFFFFFFFLnet/minecraft/util/math/Direction;)V",
                    ordinal = 0
            ),
            locals = LocalCapture.CAPTURE_FAILHARD,
            cancellable = true
    )
    private void onRenderSides(
            EnumSet<Direction> sides,
            Matrix4f matrix,
            VertexConsumer vertexConsumer,
            CallbackInfo ci,
            float f, float g
    ) {
        if (ModConfig.getInstance().enable) {
            // 自定义替换绘制逻辑
            renderSide(sides, matrix, vertexConsumer, 0.0F, 1.0F, f, g, 1.0F, 1.0F, 1.0F, 1.0F, Direction.SOUTH);
            renderSide(sides, matrix, vertexConsumer, 0.0F, 1.0F, g, f, 0.0F, 0.0F, 0.0F, 0.0F, Direction.NORTH);
            renderSide(sides, matrix, vertexConsumer, 1.0F, 1.0F, g, f, 0.0F, 1.0F, 1.0F, 0.0F, Direction.EAST);
            renderSide(sides, matrix, vertexConsumer, 0.0F, 0.0F, f, g, 0.0F, 1.0F, 1.0F, 0.0F, Direction.WEST);
            renderSide(sides, matrix, vertexConsumer, 0.0F, 1.0F, g, g, 1.0F, 1.0F, 0.0F, 0.0F, Direction.UP);
            renderSide(sides, matrix, vertexConsumer, 0.0F, 1.0F, f, f, 0.0F, 0.0F, 1.0F, 1.0F, Direction.DOWN);
            ci.cancel();
        }
    }
}
