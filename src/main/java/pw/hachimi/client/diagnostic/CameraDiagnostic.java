package pw.hachimi.client.diagnostic;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import pw.hachimi.client.Bootstrap;
import pw.hachimi.client.Mc;

public final class CameraDiagnostic {
   private static final int MAX_FRAMES = 900;
   private static final DateTimeFormatter FILE_TIME = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");
   private static final StringBuilder DATA = new StringBuilder(196608);
   private static boolean recording;
   private static int frameCount;
   private static Path outputPath;

   private CameraDiagnostic() {
   }

   public static boolean start() {
      if (recording) {
         Bootstrap.Oa("Camera diagnostic is already recording.");
         return false;
      }
      DATA.setLength(0);
      frameCount = 0;
      String timestamp = LocalDateTime.now().format(FILE_TIME);
      outputPath = Mc.client.runDirectory.toPath().resolve("Hachimi").resolve("camera-diagnostic-" + timestamp + ".log");
      recording = true;
      Bootstrap.Oa("Camera diagnostic started. Reproduce the movement/turning stutter, then run .camdiag stop. Max frames: {}", MAX_FRAMES);
      Bootstrap.Oa("Output: {}", outputPath.toAbsolutePath());
      return true;
   }

   public static void record(float tickProgress, ClientPlayerEntity player, Camera camera) {
      if (!recording || player == null || camera == null || frameCount >= MAX_FRAMES) {
         return;
      }

      Vec3d pos = new Vec3d(player.getX(), player.getY(), player.getZ());
      Vec3d lerpedPos = player.getLerpedPos(tickProgress);
      Vec3d lastRenderPos = player.getLastRenderPos();
      Vec3d cameraPosVec = player.getCameraPosVec(tickProgress);
      Vec3d finalCameraPos = camera.getCameraPos();

      DATA.append("FRAME=").append(frameCount)
         .append(" TICK_PROGRESS=").append(tickProgress)
         .append(" PLAYER_POS=").append(pos)
         .append(" PLAYER_LAST_RENDER_POS=").append(lastRenderPos)
         .append(" PLAYER_LERPED_POS=").append(lerpedPos)
         .append(" PLAYER_CAMERA_POS_VEC=").append(cameraPosVec)
         .append(" CAMERA_FINAL_POS=").append(finalCameraPos)
         .append(" PLAYER_YAW=").append(player.getYaw())
         .append(" PLAYER_PITCH=").append(player.getPitch())
         .append(" PLAYER_LERPED_YAW=").append(player.getLerpedYaw(tickProgress))
         .append(" PLAYER_LERPED_PITCH=").append(player.getLerpedPitch(tickProgress))
         .append(" CAMERA_YAW=").append(camera.getYaw())
         .append(" CAMERA_PITCH=").append(camera.getPitch())
         .append('\n');
      frameCount++;
   }

   public static void stop() {
      if (!recording) {
         Bootstrap.Oa("Camera diagnostic is not recording.");
         return;
      }
      recording = false;
      try {
         Files.createDirectories(outputPath.getParent());
         Files.writeString(outputPath, DATA.toString(), StandardCharsets.UTF_8);
         Bootstrap.Oa("Camera diagnostic saved: {} frames, {}", frameCount, outputPath.toAbsolutePath());
      } catch (IOException exception) {
         Bootstrap.Ob("Could not save camera diagnostic log: " + exception.getMessage());
         exception.printStackTrace();
      } finally {
         DATA.setLength(0);
      }
   }

   public static boolean isRecording() {
      return recording;
   }
}
