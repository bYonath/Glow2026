package frc.robot.subsystems.turret;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import frc.robot.Constants;
import frc.robot.util.LimelightHelpers;
import org.littletonrobotics.junction.Logger;

public class TurretIONeo implements TurretIO {

  // One Motor?
  // Could add the shooting stuff here too!
  private SparkMax turretMotor;
  private DutyCycleEncoder turretEncoder;
  // Prolly will put the aim and shoot motor code here too!
  private SparkFlex shootMotor;
  private DutyCycleEncoder shootEncoder;
  // Add some stuff with the vision targeting here

  // Motor Configuration stuffs
  private SparkMaxConfig turretMotorConfig;
  private SparkFlexConfig shootMotorConfig;

  public TurretIONeo() {
    // Turret Rotation Mechanism
    turretMotor = new SparkMax(Constants.TURRET_MOTOR_ID, MotorType.kBrushless);
    turretEncoder = new DutyCycleEncoder(Constants.TURRET_ENCODER_PORT);

    // Shooter Configuration
    turretMotorConfig = new SparkMaxConfig();
    turretMotorConfig.idleMode(IdleMode.kBrake);

    turretMotor.configure(turretMotorConfig, 
      ResetMode.kResetSafeParameters, 
      PersistMode.kPersistParameters);

    // Shooting Mechanism
    shootMotor = new SparkFlex(0, MotorType.kBrushless);
    shootEncoder = new DutyCycleEncoder(Constants.SHOOTER_ENCODER_PORT);

    // Shooter Configuration
    shootMotorConfig = new SparkFlexConfig();
    shootMotorConfig.idleMode(IdleMode.kBrake);

    shootMotor.configure(shootMotorConfig, 
      ResetMode.kResetSafeParameters, 
      PersistMode.kPersistParameters);
  }

  public void rotate(double value) {
    turretMotor.set(value);
  }

  public void shoot(double value)
  {
    shootMotor.set(value);
  }

  public double getAngle() {
    return( (turretEncoder.get() - Constants.TURRET_OFFSET)
        * ((double) Constants.TURRET_ENCODER_GEAR / Constants.TURRET_MAIN_GEAR));
  }

  public double getTx() {
    return LimelightHelpers.getTX(Constants.TurretLimelight);
  }

  public double getTy() {
    return LimelightHelpers.getTY(Constants.TurretLimelight);
  }

  public void updateValues() {}

  public void log() {
    Logger.recordOutput("Turret Angle", getAngle());
    Logger.recordOutput("Turret Speed", turretMotor.get());
  }
}
