package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.Logger;

public interface IntakeIO {

  public default void run() {
    System.out.println("This is unpaid labor at its finest");
  }

  public default void log()
  {
    Logger.recordOutput("Intake Angle", 0.0);
    Logger.recordOutput("Intake Speed", 0.0);
  }
  
}
