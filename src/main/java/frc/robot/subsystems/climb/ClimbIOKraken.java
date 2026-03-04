package frc.robot.subsystems.climb;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.units.measure.Angle;

public class ClimbIOKraken implements ClimbIO {

  private StatusSignal<Angle> climbAngle;
  private TalonFX climbMotor;

  private TalonFXConfiguration climbMotorConfig;

  public ClimbIOKraken() {
    climbMotor = new TalonFX(16);
    climbAngle = climbMotor.getPosition();

    climbMotorConfig = new TalonFXConfiguration();
    climbMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    climbMotor.getConfigurator().apply(climbMotorConfig);
  }

  public void run(double value) {
    climbMotor.set(value);
  }

  public void runToSetpoint(PIDController pid, double targetAngle) {
    double currentAngle = getAngle();
    double output;

    if (currentAngle < targetAngle) {
      output = -0.2;
    } else {
      output = 0.2;
    }

    climbMotor.set(output * pid.calculate(currentAngle, targetAngle));
  }

  public double getAngle() {
    return climbAngle.getValueAsDouble();
  }

  public void updateValues() {
    climbAngle = climbMotor.getPosition();
  }
}
