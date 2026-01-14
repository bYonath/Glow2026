// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.vision;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.wpilibj.smartdashboard.Field2d;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.util.LimelightHelpers;

public class Vision extends SubsystemBase {
  
  // This Might Be Redundant lol
  VisionIO vision;

  double dt_tx = LimelightHelpers.getTX(Constants.DrivetrainLimelight);
  Pose2d pose = LimelightHelpers.getBotPose2d(Constants.DrivetrainLimelight);

  /** Creates a new Vision. */
  public Vision(VisionIO vision) 
  {
    this.vision = vision;
  }

  

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    vision.updateValues();
  }
}
