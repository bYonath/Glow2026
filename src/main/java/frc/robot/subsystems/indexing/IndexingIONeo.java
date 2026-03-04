package frc.robot.subsystems.indexing;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class IndexingIONeo implements IndexingIO {

  // private TalonFX indexright;
  private TalonFX indexleft;
  private SparkFlex indexKickMotor;

  private TalonFXConfiguration indexConfig;

  public IndexingIONeo() {
    // indexright = new SparkMax(23, MotorType.kBrushless);
    // indexleft = new SparkMax(21, MotorType.kBrushless);
    // indexKickMotor = new SparkFlex(15, MotorType.kBrushless);
    // indexright = new TalonFX(23);
    indexleft = new TalonFX(21);
    indexKickMotor = new SparkFlex(15, MotorType.kBrushless);

    indexConfig = new TalonFXConfiguration();
    indexConfig.MotorOutput.NeutralMode = NeutralModeValue.Coast;

    // indexright.getConfigurator().apply(indexConfig);
    indexleft.getConfigurator().apply(indexConfig);
  }

  public void run(double value) {
    indexKickMotor.set(value * 0.5);
    // indexright.set(-value);
    indexleft.set(value);
  }
}
