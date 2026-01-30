package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.Logger;

public interface IntakeIO {

  public default void run(double value) {
    System.out.println("This is unpaid labor at its finest");
  }

  public default void runSetpoint(double target)
  {
    System.out.println("Run at setpoint");
  }

  public default void log() {
    Logger.recordOutput("Intake Angle", 0.0);
    Logger.recordOutput("Intake Speed", 0.0);
  }

  public default void updateValues()
  {
    
  }
}
