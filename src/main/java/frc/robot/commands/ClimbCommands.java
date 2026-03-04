package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.climb.Climb;

public class ClimbCommands {

  public static Command runClimb(Climb climb, double value) {
    return Commands.run(
        () -> {
          // System.out.println("Running");
          climb.run(value);
        },
        climb);
  }

  public static Command climbToSetpoint(Climb climb, double angle) {
    return Commands.run(
        () -> {
          climb.runToSetpoint(angle);
        },
        climb);
  }
}
