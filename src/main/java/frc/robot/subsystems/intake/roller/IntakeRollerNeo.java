package frc.robot.subsystems.intake.roller;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import frc.robot.Constants;

public class IntakeRollerNeo implements IntakeRollerIO {

  private SparkFlex IntakeRollerMotor;

  public IntakeRollerNeo() {
    IntakeRollerMotor = new SparkFlex(Constants.INTAKE_ROLLER_MOTOR_ID, MotorType.kBrushless);
  }

  public void run(double value) {
    IntakeRollerMotor.set(value);
  }
}
