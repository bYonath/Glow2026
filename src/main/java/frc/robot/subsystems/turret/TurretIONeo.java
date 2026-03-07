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
  private SparkFlex shootMotorFollower;
  // Add some stuff with the vision targeting here

  // Motor Configuration stuffs
  private TalonFXConfiguration turretMotorConfig;
  private SparkFlexConfig shootMotorConfig;
  private SparkFlexConfig shootFollowerConfig;

  public TurretIONeo() {
    // Turret Rotation Mechanism
    turretMotor = new TalonFX(Constants.TURRET_MOTOR_ID);
    turretEncoder = turretMotor.getPosition();

    // Turret configuration
    turretMotorConfig = new TalonFXConfiguration();
    turretMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    // turretMotorConfig.HardwareLimitSwitch.

    // Shooting Mechanism
    shootMotor = new SparkFlex(Constants.TURRET_SHOOT_MOTOR_ID, MotorType.kBrushless);
    shootMotorFollower = new SparkFlex(Constants.TURRET_SHOOT_FOLLOWER_ID, MotorType.kBrushless);

    // Shooter Configuration
    shootMotorConfig = new SparkFlexConfig();
    shootMotorConfig.idleMode(IdleMode.kBrake);
    // shootMotorConfig.closedLoop
    //   .p(0)
    //   .i(0)
    //   .d(0)
    //   .feedForward
    //   .kA(0, ClosedLoopSlot.kSlot1)
    //   .kS(0, ClosedLoopSlot.kSlot1)
    //   .kV(0, ClosedLoopSlot.kSlot1);

    shootFollowerConfig = new SparkFlexConfig();
    shootFollowerConfig.follow(shootMotor.getDeviceId(), true);

    shootMotor.configure(
        shootMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    shootMotorFollower.configure(
        shootFollowerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void rotate(double value) {
    // turretMotor.getVelocity().getValueAsDouble();

    turretMotor.set(value);
  }

  public void shoot(double value) {
    shootMotor.set(value);
  }

  public void idle() {
    shootMotor.set(0);
    turretMotor.set(0);
  }

  public double getTurretAngle() {

    double idkWhatToCallDis =
        ((turretEncoder.getValueAsDouble() * 360)
            * ((double) Constants.TURRET_ENCODER_GEAR / Constants.TURRET_MAIN_GEAR));

    return idkWhatToCallDis / 3;
    // - Constants.TURRET_OFFSET;
    // return Math.toRadians(turretEncoder.getValueAsDouble() * 360 - Constants.TURRET_OFFSET);
    // return turretEncoder.get();
    // return turretEncoder.getValueAsDouble();
  }

  public double getTx() {
    return LimelightHelpers.getTX(Constants.TurretLimelight);
  }

  public double getTy() {
    return LimelightHelpers.getTY(Constants.TurretLimelight);
  }

  public void updateValues() {
    turretEncoder = turretMotor.getPosition();
  }

  public void log() {
    Logger.recordOutput("Turret Angle", getTurretAngle());
    Logger.recordOutput("Turret Speed", turretMotor.get());
  }
}
