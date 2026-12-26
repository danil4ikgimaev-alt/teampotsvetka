package totemswap.mixin;

import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import totemswap.Teammates;

@Mixin(Entity.class)
public class ColorMixin {
    @Inject(method = "getTeamColorValue", at = @At("HEAD"), cancellable = true)
    private void teamColor(CallbackInfoReturnable<Integer> cir) {
        if (Teammates.highlighted((Entity) (Object) this)) cir.setReturnValue(0xFF0000);
    }
}
