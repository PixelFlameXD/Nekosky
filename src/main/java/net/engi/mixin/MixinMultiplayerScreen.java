package net.engi.mixin;

import net.engi.nekosky.Nekosky;
import net.engi.nekosky.LoginScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(JoinMultiplayerScreen.class)
public abstract class MixinMultiplayerScreen extends Screen implements Renderable {

    protected MixinMultiplayerScreen(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo ci) {

        Nekosky.INSTANCE.setSessionValid(null);
        Nekosky.INSTANCE.setHasValidationStarted(false);

        int loginButtonX = this.width - 90;
        int textX = 0;
        int buttonY = 5;
        int buttonWidth = 80;
        int buttonHeight = 20;
        this.addRenderableWidget(Button.builder(Component.literal("Login"), button -> {
            Minecraft.getInstance().gui.setScreen(new LoginScreen());
        }).bounds(loginButtonX, buttonY, buttonWidth, buttonHeight).build());
    }


}