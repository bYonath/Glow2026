package frc.robot.subsystems.vision;

import edu.wpi.first.math.geometry.Pose2d;
import org.littletonrobotics.junction.AutoLog;

public interface VisionIO {

  @AutoLog
  public static class VisionValues {
    double turret_tx = 0;
    double turret_ty = 0;

    Pose2d drivetrain_pose = new Pose2d();
  }

  public default void updateValues() {}
}
