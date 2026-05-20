package kite.endportalrenderfix.mixin;

import kite.endportalrenderfix.config.ModConfig;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.TheEndPortalBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TheEndPortalBlockEntity.class)
public class MixinEndPortalBlockEntity {

    @Inject(method = "shouldRenderFace", at = @At("HEAD"), cancellable = true)
    private void shouldRenderFace(Direction direction, CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.getInstance().enable) {
            cir.setReturnValue(true);
        }
    }
}
