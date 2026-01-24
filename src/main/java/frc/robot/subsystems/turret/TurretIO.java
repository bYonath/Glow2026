package frc.robot.subsystems.turret;

import org.littletonrobotics.junction.Logger;

public interface TurretIO {

  public default void run(double value) {
    System.out.println("Running Turret");
  }

  public default void runSetPoint()
  {
    System.out.println("Set point turret");
  }

  public default double getAngle() {
    return 0.0;
  }

  public default void log()
  {
    Logger.recordOutput("Turret Angle", 0.0);
    Logger.recordOutput("Turret Speed", 0.0);
  }
}
