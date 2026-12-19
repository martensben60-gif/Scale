package dev.pvpscale.mixin;

import dev.pvpscale.gui.ItemScaleScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
    @Shadow public abstract Window getWindow();
    @Shadow public abstract void setScreen(net.minecraft.client.gui.screen.Screen screen);
    @Shadow public net.minecraft.client.gui.screen.Screen currentScreen;

    @Unique
    private boolean pvpItemScale$wasRightShiftDown;

    @Inject(method = "tick", at = @At("TAIL"))
    private void pvpItemScale$checkMenuKey(CallbackInfo ci) {
        long handle = getWindow().getHandle();
        boolean down = GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
        if (down && !pvpItemScale$wasRightShiftDown && currentScreen == null) {
            setScreen(new ItemScaleScreen());
        }
        pvpItemScale$wasRightShiftDown = down;
    }
}
