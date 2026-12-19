package dev.pvpscale.mixin;

import dev.pvpscale.ScaleConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Inject(
        method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
        at = @At("HEAD")
    )
    private void pvpItemScale$beforeRender(
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext context,
        MatrixStack matrices,
        OrderedRenderCommandQueue queue,
        int light,
        CallbackInfo ci
    ) {
        if (!pvpItemScale$shouldScale(entity, context, stack)) return;
        float scale = ScaleConfig.getScale(stack);
        if (Math.abs(scale - 1.0f) < 0.001f) return;
        matrices.push();
        matrices.scale(scale, scale, scale);
    }

    @Inject(
        method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
        at = @At("RETURN")
    )
    private void pvpItemScale$afterRender(
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext context,
        MatrixStack matrices,
        OrderedRenderCommandQueue queue,
        int light,
        CallbackInfo ci
    ) {
        if (!pvpItemScale$shouldScale(entity, context, stack)) return;
        float scale = ScaleConfig.getScale(stack);
        if (Math.abs(scale - 1.0f) >= 0.001f) matrices.pop();
    }

    private static boolean pvpItemScale$shouldScale(LivingEntity entity, ItemDisplayContext context, ItemStack stack) {
        MinecraftClient client = MinecraftClient.getInstance();
        return entity == client.player
            && stack != null && !stack.isEmpty()
            && (context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                || context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND);
    }
}
