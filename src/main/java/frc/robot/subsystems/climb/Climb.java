// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.climb;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.util.LoggedTunableNumber;

public class Climb extends SubsystemBase {

  private ClimbIO climb;
  private PIDController climbPID;

  LoggedTunableNumber climbP = new LoggedTunableNumber("/climb/p", 0.01);
  LoggedTunableNumber climbI = new LoggedTunableNumber("/climb/p", 0.0);
  LoggedTunableNumber climbD = new LoggedTunableNumber("/climb/p", 0.0);

  /** Creates a new Climb. */
  public Climb(ClimbIO climb) {
    this.climb = climb;
    climbPID = new PIDController(climbP.getAsDouble(), climbI.getAsDouble(), climbD.getAsDouble());

    climbPID.setTolerance(3);
  }

  public void run(double value) {
    climb.run(value);
  }

  public void runToSetpoint(double angle) {
    climb.runToSetpoint(climbPID, angle);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    climb.updateValues();
    climb.log();

    LoggedTunableNumber.ifChanged(
        hashCode(), (pid) -> climbPID.setPID(pid[0], pid[1], pid[2]), climbP, climbI, climbD);
  }
}
