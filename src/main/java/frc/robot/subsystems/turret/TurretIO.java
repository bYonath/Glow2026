package frc.robot.subsystems.turret;

import org.littletonrobotics.junction.Logger;

public interface TurretIO {

  public default void rotate(double value) {
    // System.out.println("Running Turret");
  }

  public default void shoot(double value) {
    // System.out.println("Shooting Turret");
  }

  public default double getVelocity() {
    return 0.0;
  }

  public default void idle() {}

  public default double getTurretAngle() {
    return 0.0;
  }

  public default double getAnglerAngle() {
    return 0.0;
  }

  public default double getTx() {
    return 0;
  }

  public default double getTy() {
    return 0;
  }

  public default void updateValues() {}

  public default void log() {
    Logger.recordOutput("Turret Angle", 0.0);
    Logger.recordOutput("Turret Speed", 0.0);
  }
}
