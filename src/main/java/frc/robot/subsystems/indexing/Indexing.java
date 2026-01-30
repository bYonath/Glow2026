// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.indexing;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Indexing extends SubsystemBase {

  IndexingIO indexing;

  /** Creates a new Indexing. */
  public Indexing(IndexingIO indexing) {
    this.indexing = indexing;
  }

  public void run(double value) {
    indexing.run(value);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
