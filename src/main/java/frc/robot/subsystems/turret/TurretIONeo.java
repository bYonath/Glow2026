package frc.robot.subsystems.turret;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.Encoder;
import frc.robot.Constants;

public class TurretIONeo implements TurretIO {

  // One Motor?
  // Could add the shooting stuff here too!

  private SparkMax turretMotor;
  private Encoder turretEncoder;
  // Prolly will put the aim and shoot motor code here too!

  public TurretIONeo() 
  {
    turretMotor = new SparkMax(Constants.TURRET_MOTOR_ID, MotorType.kBrushless);
  }

  public void run(double value)
  {
    turretMotor.set(value);
  }
}
