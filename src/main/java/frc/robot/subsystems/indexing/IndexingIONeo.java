package frc.robot.subsystems.indexing;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkMax;

public class IndexingIONeo implements IndexingIO {

  private SparkMax indexMotor1;
  private SparkMax indexMotor2;
  private SparkFlex indexMotor3;
  
  private SparkMax indexMotorThingiThatGoesSpinLikeSomeMadPerson;

  public IndexingIONeo() {
    indexMotor1 = new SparkMax(0, MotorType.kBrushless);
    indexMotor2 = new SparkMax(0, MotorType.kBrushless);
    indexMotor3 = new SparkFlex(0, MotorType.kBrushless);

    indexMotorThingiThatGoesSpinLikeSomeMadPerson = new SparkMax(0, MotorType.kBrushless);
  }

  public void run(double value) {
    indexMotor2.set(value);
  }

  public void runThatThingForever(double value)
  {
    indexMotorThingiThatGoesSpinLikeSomeMadPerson.set(value);
  }
}
