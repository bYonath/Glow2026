package frc.robot.subsystems.vision;

import frc.robot.Constants;
import frc.robot.util.LimelightHelpers;

public class VisionIOLimelight implements VisionIO {
  VisionValues values;

  // Ill put the turret vision implementation here
  public VisionIOLimelight() {
    values = new VisionValues();
  }

  public void updateValues() {
    values.turret_tx = LimelightHelpers.getTX(Constants.TurretLimelight);
    values.turret_ty = LimelightHelpers.getTY(Constants.TurretLimelight);

    values.drivetrain_pose = LimelightHelpers.getBotPose2d(Constants.DrivetrainLimelight);
  }
}
