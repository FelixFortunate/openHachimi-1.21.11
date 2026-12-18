package pw.hachimi.client.mixin;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pw.hachimi.client.event.render.RenderEntityEvent;
import pw.hachimi.client.event.render.RenderEvent5;
import pw.hachimi.client.render.RenderStateRegistry;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(EntityRenderManager.class)
public class EntityRenderDispatcherMixin {
   @Inject(method = "getAndUpdateRenderState(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/entity/state/EntityRenderState;", at = @At("RETURN"))
   private void captureRenderState(Entity entity, float tickProgress, CallbackInfoReturnable<EntityRenderState> cir) {
      RenderStateRegistry.putEntity(cir.getReturnValue(), entity);
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V", at = @At("HEAD"), cancellable = true)
   private void hookRenderHead(EntityRenderState state, CameraRenderState cameraState, double offsetX, double offsetY, double offsetZ, MatrixStack matrices, OrderedRenderCommandQueue queue, CallbackInfo ci) {
      Entity entity = RenderStateRegistry.getEntity(state);
      if (entity != null) {
         RenderEntityEvent event = new RenderEntityEvent(entity);
         EventBusImpl.INSTANCE.rC(event);
         if (event.aik()) ci.cancel();
      }
   }

   @Inject(method = "render(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/client/render/state/CameraRenderState;DDDLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;)V", at = @At("RETURN"))
   private void hookRenderTail(EntityRenderState state, CameraRenderState cameraState, double offsetX, double offsetY, double offsetZ, MatrixStack matrices, OrderedRenderCommandQueue queue, CallbackInfo ci) {
      Entity entity = RenderStateRegistry.getEntity(state);
      if (entity != null) {
         EventBusImpl.INSTANCE.rC(new RenderEvent5(entity, offsetX, offsetY, offsetZ, entity.getYaw(), entity.getPitch(), matrices, null));
      }
   }
}
