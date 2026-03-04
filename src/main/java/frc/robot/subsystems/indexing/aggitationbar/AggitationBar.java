// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.indexing.aggitationbar;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class AggitationBar extends SubsystemBase {

  private AggitationIO aggitation;

  /** Creates a new AggitationBar. */
  public AggitationBar(AggitationIO aggitation) {
    this.aggitation = aggitation;
  }

  public void run(double value) {
    aggitation.run(value);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
