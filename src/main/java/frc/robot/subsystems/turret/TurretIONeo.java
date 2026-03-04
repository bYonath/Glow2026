package frc.robot.subsystems.turret;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;
import edu.wpi.first.units.measure.Angle;
import frc.robot.Constants;
import frc.robot.util.LimelightHelpers;
import org.littletonrobotics.junction.Logger;

public class TurretIONeo implements TurretIO {

  // One Motor?
  // Could add the shooting stuff here too!
  private TalonFX turretMotor;
  private StatusSignal<Angle> turretEncoder;
  // Prolly will put the aim and shoot motor code here too!
  private SparkFlex shootMotor;
  private TalonFX anglerMotor;
  private StatusSignal<Angle> anglerEncoder;
  // Add some stuff with the vision targeting here

  // Motor Configuration stuffs
  private TalonFXConfiguration turretMotorConfig;
  private SparkFlexConfig shootMotorConfig;

  private TalonFXConfiguration anglerMotorConfig;

  public TurretIONeo() {
    // Turret Rotation Mechanism
    turretMotor = new TalonFX(Constants.TURRET_MOTOR_ID);
    turretEncoder = turretMotor.getPosition();

    // Shooter Configuration
    turretMotorConfig = new TalonFXConfiguration();
    turretMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    // Shooting Mechanism
    shootMotor = new SparkFlex(Constants.TURRET_SHOOT_MOTOR_ID, MotorType.kBrushless);

    anglerMotor = new TalonFX(18);
    anglerEncoder = anglerMotor.getPosition();

    anglerMotorConfig = new TalonFXConfiguration();
    anglerMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

    anglerMotor.getConfigurator().apply(anglerMotorConfig);

    // Shooter Configuration
    shootMotorConfig = new SparkFlexConfig();
    shootMotorConfig.idleMode(IdleMode.kBrake);

    shootMotor.configure(
        shootMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void rotate(double value) {
    turretMotor.set(value);
  }

  public void shoot(double value) {
    shootMotor.set(value);
  }

  public void angle(double value) {
    anglerMotor.set(value);
  }

  public void idle() {
    shootMotor.set(0);
    turretMotor.set(0);
    anglerMotor.set(0);
  }

  public double getTurretAngle() {
    return ((turretEncoder.getValueAsDouble() * 360)
        * ((double) Constants.TURRET_ENCODER_GEAR / Constants.TURRET_MAIN_GEAR));
    // - Constants.TURRET_OFFSET;
    // return Math.toRadians(turretEncoder.getValueAsDouble() * 360 - Constants.TURRET_OFFSET);
    // return turretEncoder.get();
    // return turretEncoder.getValueAsDouble();
  }

  public double getAnglerAngle() {
    return (anglerEncoder.getValueAsDouble());
  }

  public double getTx() {
    return LimelightHelpers.getTX(Constants.TurretLimelight);
  }

  public double getTy() {
    return LimelightHelpers.getTY(Constants.TurretLimelight);
  }

  public void updateValues() {
    turretEncoder = turretMotor.getPosition();
    anglerEncoder = anglerMotor.getPosition();
  }

  public void log() {
    Logger.recordOutput("Turret Angle", getTurretAngle());
    Logger.recordOutput("Turret Speed", turretMotor.get());
  }
}
