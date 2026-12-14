package pw.hachimi.client.mixin;

import net.minecraft.client.render.block.entity.AbstractSignBlockEntityRenderer;
import net.minecraft.client.render.block.entity.state.SignBlockEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pw.hachimi.client.event.render.RenderTextEvent;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(AbstractSignBlockEntityRenderer.class)
public abstract class SignBlockEntityRendererMixin {
   @Inject(
      method = "renderText(Lnet/minecraft/client/render/block/entity/state/SignBlockEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Z)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hachimi$renderText(
      SignBlockEntityRenderState renderState,
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      boolean front,
      CallbackInfo callbackInfo
   ) {
      RenderTextEvent event = new RenderTextEvent();
      EventBusImpl.INSTANCE.rC(event);
      if (event.aik()) {
         callbackInfo.cancel();
      }
   }
}
