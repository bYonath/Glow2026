package frc.robot.commands;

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

  public static Command idleTurret(Turret turret) {
    return Commands.run(
        () -> {
          turret.rotate(0);
          // turret.shoot(0);
        },
        turret);
  }

  public static Command shootTurret(Turret turret, double value) {
    return Commands.run(
        () -> {
          turret.shoot(value);
          System.out.println("Shooting");
        },
        turret);
  }

  public static Command manualTurret(Turret turret, double value) {
    return Commands.run(
        () -> {
          turret.rotate(value);
        },
        turret);
  }
}
