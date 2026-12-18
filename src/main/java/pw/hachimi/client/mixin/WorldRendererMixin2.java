package pw.hachimi.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pw.hachimi.client.event.render.RenderEvent14;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin2 {
   @WrapOperation(
      method = "render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;isThirdPerson()Z")
   )
   private boolean hachimi$allowThirdPerson(Camera camera, Operation<Boolean> original) {
      RenderEvent14 event = new RenderEvent14(camera);
      EventBusImpl.INSTANCE.rC(event);
      return event.aik() || original.call(camera);
   }
}
