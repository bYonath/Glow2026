package frc.robot.subsystems.indexing;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class IndexingIONeo implements IndexingIO {

  private SparkMax indexright;
  private SparkMax indexleft;
  private SparkFlex indexMotorkick;

  private SparkMax indexMotorThingiThatGoesSpinLikeSomeMadPerson;

  public IndexingIONeo() {
    indexright = new SparkMax(23, MotorType.kBrushless);
    indexleft = new SparkMax(21, MotorType.kBrushless);
    indexMotorkick = new SparkFlex(15, MotorType.kBrushless);

    indexMotorThingiThatGoesSpinLikeSomeMadPerson = new SparkMax(16, MotorType.kBrushless);
  }

  public void run(double value) {
    indexMotorkick.set(value);
    indexright.set(value);
    indexleft.set(value);
  }

  public void runThatThingForever(double value) {
    indexMotorThingiThatGoesSpinLikeSomeMadPerson.set(value);
  }
}
