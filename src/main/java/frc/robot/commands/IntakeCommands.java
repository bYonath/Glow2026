package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.intake.arm.IntakeArm;
import frc.robot.subsystems.intake.roller.IntakeRoller;

public class IntakeCommands {

  public static Command rotateIntake(IntakeArm intake, double setpoint) {
    return Commands.run(
        () -> {
          intake.runSetpoint(setpoint);
        },
        intake);
  }

  public static Command manualRotateIntake(IntakeArm intakeArm, double value) {
    return Commands.run(
        () -> {
          intakeArm.run(value);
        },
        intakeArm);
  }

  public static Command runIntakeRoller(IntakeRoller intakeRoller, double value) {
    return Commands.run(
        () -> {
          intakeRoller.run(value);
        },
        intakeRoller);
  }

  // I dont even need this lmao
  // public static Command intakeToggle(IntakeArm intakeArm, boolean isActive) {
  //   if (isActive) {
  //     return rotateIntake(intakeArm, 0);
  //   } else {
  //     return rotateIntake(intakeArm, 0);
  //   }
  // }
}
