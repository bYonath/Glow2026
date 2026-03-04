package frc.robot.subsystems.climb;

import edu.wpi.first.math.controller.PIDController;
import org.littletonrobotics.junction.Logger;

public interface ClimbIO {

  public default void run(double value) {}

  public default void runToSetpoint(PIDController pid, double value) {}

  public default double getAngle() {
    return 0.0;
  }

  public default void log() {
    Logger.recordOutput("Climb Angle: ", 0.0);
    Logger.recordOutput("Climb Speed: ", 0.0);
  }

  public default void updateValues() {}
}
