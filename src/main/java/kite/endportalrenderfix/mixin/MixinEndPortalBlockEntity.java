package kite.endportalrenderfix.mixin;

import kite.endportalrenderfix.config.ModConfig;
import net.minecraft.block.entity.EndPortalBlockEntity;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EndPortalBlockEntity.class)
public class MixinEndPortalBlockEntity {

    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true)
    private void shouldDrawSide(Direction direction, CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.getInstance().enable) {
            cir.setReturnValue(true);
        }
    }
}
