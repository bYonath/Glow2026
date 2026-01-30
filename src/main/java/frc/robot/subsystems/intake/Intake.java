// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase {

  IntakeIO intake;

  /** Creates a new Intake. */
  public Intake(IntakeIO intake) {
    this.intake = intake;
  }

  public void run(double value) {
    intake.run(value);
  }

  public void runSetpoint(double target)
  {
    intake.runSetpoint(target);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    intake.log();
  }
}
