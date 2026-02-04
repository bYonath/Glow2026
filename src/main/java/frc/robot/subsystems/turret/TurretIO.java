package frc.robot.subsystems.turret;

import org.littletonrobotics.junction.Logger;

public interface TurretIO {

  public default void rotate(double value) {
    System.out.println("Running Turret");
  }

  public default void shoot(double value)
  {
    System.out.println("Shooting Turret");
  }

  public default void rotateToAngle(double angle) {
    System.out.println("turret to angle");
  }

  public default double getAngle() {
    return 0.0;
  }

  public default void log() {
    Logger.recordOutput("Turret Angle", 0.0);
    Logger.recordOutput("Turret Speed", 0.0);
  }
}
