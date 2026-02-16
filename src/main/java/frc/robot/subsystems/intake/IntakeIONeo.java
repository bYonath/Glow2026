package frc.robot.subsystems.intake;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.Encoder;
import frc.robot.Constants;

import org.littletonrobotics.junction.Logger;

public class IntakeIONeo implements IntakeIO {

  private DutyCycleEncoder IntakeEncoder;
  private SparkMax IntakeMotor;

  private SparkMaxConfig IntakeMotorConfig;

  public IntakeIONeo() {
    IntakeEncoder = new DutyCycleEncoder(0);
    IntakeMotor = new SparkMax(0, MotorType.kBrushless);

    IntakeMotorConfig = new SparkMaxConfig();
    IntakeMotorConfig.idleMode(IdleMode.kBrake);

    IntakeMotor.configure(IntakeMotorConfig, 
      ResetMode.kResetSafeParameters, 
      PersistMode.kPersistParameters);
  }

  public double getAngle()
  {
    return IntakeEncoder.get() - Constants.INTAKE_OFFSET;
  }

  public void run(double value) {
    IntakeMotor.set(value);
  }

  public void runSetpoint(double target, PIDController IntakePID) {

    double speedMult;
    double currentPos = getAngle();

    if (currentPos > target) {
      speedMult = -Constants.INTAKE_RUN_VALUE;
    } else {
      speedMult = Constants.INTAKE_RUN_VALUE;
    }

    double output = IntakePID.calculate(currentPos, target);

    IntakeMotor.set(output * speedMult);
  }

  public void log() {
    Logger.recordOutput("Intake Motor Speed: ", IntakeMotor.get());
    Logger.recordOutput("Intake Angle", IntakeEncoder.get());
  }

  // Need to configure networktables tuning stuff
}
