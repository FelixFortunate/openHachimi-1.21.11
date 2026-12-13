package pw.hachimi.client.mixin;

import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pw.hachimi.client.event.ClipToSpaceEvent;
import pw.hachimi.client.event.render.RenderUnderwaterOverlayEvent;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(Camera.class)
public abstract class CameraMixin2 {
   @Inject(method = "getSubmersionType()Lnet/minecraft/block/enums/CameraSubmersionType;", at = @At("HEAD"), cancellable = true)
   private void hookGetSubmersionType(CallbackInfoReturnable callbackInfoReturnable) {
      RenderUnderwaterOverlayEvent renderUnderwaterOverlayEvent = new RenderUnderwaterOverlayEvent(null);
      EventBusImpl.INSTANCE.rC(renderUnderwaterOverlayEvent);
      if (renderUnderwaterOverlayEvent.aik()) {
         callbackInfoReturnable.setReturnValue(CameraSubmersionType.NONE);
         callbackInfoReturnable.cancel();
      }
   }

   @Inject(method = "clipToSpace(F)F", at = @At("HEAD"), cancellable = true)
   private void hookClipToSpace(float f, CallbackInfoReturnable callbackInfoReturnable) {
      ClipToSpaceEvent clipToSpaceEvent = new ClipToSpaceEvent(f);
      EventBusImpl.INSTANCE.rC(clipToSpaceEvent);
      if (clipToSpaceEvent.aik()) {
         callbackInfoReturnable.setReturnValue(clipToSpaceEvent.TW());
         callbackInfoReturnable.cancel();
      }
   }
}
