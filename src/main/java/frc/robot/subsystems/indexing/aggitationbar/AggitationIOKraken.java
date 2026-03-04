package frc.robot.subsystems.indexing.aggitationbar;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class AggitationIOKraken implements AggitationIO {

  private TalonFX AggitationMotor;
  private TalonFXConfiguration AggitationConfig;

  public AggitationIOKraken() {
    // AggitationMotor = new TalonFX(16, CANBus.roboRIO());
    AggitationMotor = new TalonFX(30);
    AggitationConfig = new TalonFXConfiguration();
    AggitationConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;

    AggitationMotor.getConfigurator().apply(AggitationConfig);
  }

  public void run(double value) {
    AggitationMotor.set(value);
  }
}
