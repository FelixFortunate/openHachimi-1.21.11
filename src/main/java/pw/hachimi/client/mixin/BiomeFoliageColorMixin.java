package pw.hachimi.client.mixin;

import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pw.hachimi.client.event.render.GetDefaultColorEvent;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(Biome.class)
public abstract class BiomeFoliageColorMixin {
   @Inject(method = "getDefaultFoliageColor()I", at = @At("HEAD"), cancellable = true)
   private void hachimi$getDefaultFoliageColor(CallbackInfoReturnable<Integer> callbackInfo) {
      GetDefaultColorEvent event = new GetDefaultColorEvent();
      EventBusImpl.INSTANCE.rC(event);
      if (event.aik()) {
         callbackInfo.setReturnValue(event.MQ());
      }
   }
}
