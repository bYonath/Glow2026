// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Turret extends SubsystemBase {

  TurretIO turret;

  /** Creates a new Turret. */
  public Turret(TurretIO turret) {
    this.turret = turret;
  }

  public void rotate(double value) {
    turret.rotate(value);
  }

  // Note to self, Ill probably do stuff with setpoints here
  public void rotateToAngle(double angle) 
  {
    turret.rotateToAngle(angle);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    turret.log();
  }
}
