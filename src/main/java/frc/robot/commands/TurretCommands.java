package frc.robot.commands;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.turret.Turret;

public class TurretCommands {

  public static Command targetAngle(Turret turret) {
    return Commands.run(
        () -> {
          System.out.println("Targeting Turret");
          turret.rotateToTarget();
        },
        turret);
  }

  public static Command targetSetpoint(Turret turret, double angle) {
    return Commands.run(
        () -> {
          turret.rotateToSetpoint(angle);
        },
        turret);
  }

  public static Command idleTurret(Turret turret) {
    return Commands.run(
        () -> {
          // turret.rotate(0);
          // turret.shoot(0);
          turret.idleTurret();
        },
        turret);
  }

  public static Command shootTurret(Turret turret, double value) {
    return Commands.run(
        () -> {
          turret.shoot(value);
          SmartDashboard.putNumber("shooter speed", value);
        },
        turret);
  }

  public static Command manualTurret(Turret turret, double value) {
    return Commands.run(
        () -> {
          // System.out.println("Running");
          if ((value > 0 && turret.getTurretAngle() > 50)
              && !(value < 0 && turret.getTurretAngle() < -50)) {
            turret.rotate(0);
          } else if ((value < 0 && turret.getTurretAngle() < -50)
              && !(value > 0 && turret.getTurretAngle() > 50)) {
            turret.rotate(0);
          } else {
            turret.rotate(value);
          }
        },
        turret);
  }
}
