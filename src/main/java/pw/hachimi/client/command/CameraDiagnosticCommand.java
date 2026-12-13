package pw.hachimi.client.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.text.Text;
import pw.hachimi.client.diagnostic.CameraDiagnostic;

public final class CameraDiagnosticCommand extends ClientCommand {
   public CameraDiagnosticCommand() {
      super("CameraDiagnostic", "Record camera and player interpolation data", aep("camdiag"));
   }

   @Override
   public void aet(LiteralArgumentBuilder builder) {
      builder.then(aep("start").executes(CameraDiagnosticCommand::start));
      builder.then(aep("stop").executes(CameraDiagnosticCommand::stop));
   }

   private static int start(CommandContext context) {
      return CameraDiagnostic.start() ? 1 : 0;
   }

   private static int stop(CommandContext context) {
      CameraDiagnostic.stop();
      return 1;
   }
}
