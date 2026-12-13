package pw.hachimi.client.mixin;

import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pw.hachimi.client.event.MouseButtonEvent;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(Mouse.class)
public class MouseMixin {
   @Inject(method = "onMouseButton(JLnet/minecraft/client/input/MouseInput;I)V", at = @At("HEAD"), cancellable = true)
   private void onMouseButton(long l, net.minecraft.client.input.MouseInput mouseInput, int action, CallbackInfo callbackInfo) {
      MouseButtonEvent mouseButtonEvent = new MouseButtonEvent(mouseInput.button(), action);
      EventBusImpl.INSTANCE.rC(mouseButtonEvent);
      if (mouseButtonEvent.aik()) {
         callbackInfo.cancel();
      }
   }
}
