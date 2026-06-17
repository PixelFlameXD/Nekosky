package net.engi.mixin;

import net.engi.nekosky.Nekosky;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Minecraft.class)
public class MixinMinecraft {

    @Inject(method = "getUser", at = @At("HEAD"), cancellable = true)
    private void onGetSession(CallbackInfoReturnable<User> cir) {
        if (!Nekosky.INSTANCE.getOverrideSession()) {
            return;
        }
        cir.setReturnValue(Nekosky.INSTANCE.getCurrentSession());
    }

}
