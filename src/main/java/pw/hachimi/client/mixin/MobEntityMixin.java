package pw.hachimi.client.mixin;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.StriderEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pw.hachimi.client.event.IsAiDisabledEvent;
import pw.hachimi.client.event.IsSaddledEvent;
import pw.hachimi.eventbus.EventBusImpl;

@Mixin(MobEntity.class)
public class MobEntityMixin {
   @Inject(method = "isAiDisabled()Z", at = @At("HEAD"), cancellable = true)
   private void hookIsAiDisabled(CallbackInfoReturnable<Boolean> cir) {
      if ((Object)this instanceof PigEntity pig) {
         IsAiDisabledEvent event = new IsAiDisabledEvent(pig);
         EventBusImpl.INSTANCE.rC(event);
         if (event.aik()) {
            cir.setReturnValue(true);
         }
      }
   }

   @Inject(method = "hasSaddleEquipped()Z", at = @At("HEAD"), cancellable = true)
   private void hookHasSaddleEquipped(CallbackInfoReturnable<Boolean> cir) {
      if ((Object)this instanceof AbstractHorseEntity || (Object)this instanceof PigEntity || (Object)this instanceof StriderEntity) {
         IsSaddledEvent event = new IsSaddledEvent();
         EventBusImpl.INSTANCE.rC(event);
         if (event.aik()) {
            cir.setReturnValue(true);
         }
      }
   }
}
