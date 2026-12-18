package pw.hachimi.client.mixin;

import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugHud.class)
public abstract class DebugHudMixin {
   @Inject(
      method = "drawText(Lnet/minecraft/client/gui/DrawContext;Ljava/util/List;Z)V",
      at = @At("HEAD")
   )
   private void hachimi$addVersionLine(
      DrawContext context,
      List<String> lines,
      boolean left,
      CallbackInfo callbackInfo
   ) {
      if (left && !lines.contains("Hachimi 2.0")) {
         lines.add(Math.min(1, lines.size()), "Hachimi 2.0");
      }
   }
}
