package frc.robot.subsystems.climb;

import org.littletonrobotics.junction.Logger;

public interface ClimbIO {

  public default void run(double value) {}

  public default void log() {
    Logger.recordOutput("Climb Angle: ", 0.0);
    Logger.recordOutput("Climb Speed: ", 0.0);
  }
}
