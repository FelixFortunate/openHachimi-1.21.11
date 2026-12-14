package pw.hachimi.client.mixin;

import net.minecraft.client.render.WorldBorderRendering;
import net.minecraft.client.render.state.WorldBorderRenderState;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pw.hachimi.client.event.render.RenderWorldBorderEvent;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(WorldBorderRendering.class)
public abstract class WorldBorderRenderingMixin {
   @Inject(
      method = "render(Lnet/minecraft/client/render/state/WorldBorderRenderState;Lnet/minecraft/util/math/Vec3d;DD)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void hachimi$renderWorldBorder(
      WorldBorderRenderState state,
      Vec3d cameraPos,
      double viewDistanceBlocks,
      double farPlaneDistance,
      CallbackInfo callbackInfo
   ) {
      RenderWorldBorderEvent event = new RenderWorldBorderEvent();
      EventBusImpl.INSTANCE.rC(event);
      if (event.aik()) {
         callbackInfo.cancel();
      }
   }
}
