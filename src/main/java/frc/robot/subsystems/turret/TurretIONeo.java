package frc.robot.subsystems.turret;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkMax;
import edu.wpi.first.wpilibj.Encoder;
import frc.robot.Constants;
import org.littletonrobotics.junction.Logger;

public class TurretIONeo implements TurretIO {

  // One Motor?
  // Could add the shooting stuff here too!
  private SparkMax turretMotor;
  private Encoder turretEncoder;
  // Prolly will put the aim and shoot motor code here too!
  private SparkFlex shootMotor;
  private Encoder shootEncoder;
  // Add some stuff with the vision targeting here

  public TurretIONeo() {
    // Turret Rotation Mechanism
    turretMotor = new SparkMax(Constants.TURRET_MOTOR_ID, MotorType.kBrushless);
    turretEncoder = new Encoder(0, 0);
    // Shooting Mechanism
    shootMotor = new SparkFlex(0, MotorType.kBrushless);
    shootEncoder = new Encoder(0, 0);
  }

  public void rotate(double value) 
  {
    turretMotor.set(value);
  }

  public void rotateToAngle(double angle) 
  {
    
  }

  public double getAngle() {
    return turretEncoder.get();
  }

  public void log() {
    Logger.recordOutput("Turret Angle", getAngle());
    Logger.recordOutput("Turret Speed", turretMotor.get());
  }
}
