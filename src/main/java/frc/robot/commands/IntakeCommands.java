package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.intake.Intake;

public class IntakeCommands {

  public static Command runIntake(Intake intake, double setpoint) {
    return Commands.run(
        () -> {
          intake.runSetpoint(setpoint);
        },
        intake);
  }

  public static Command manualIntake(Intake intake, double value)
  {
    return Commands.run(()->{
      intake.run(value);
    }, intake);
  }
}
