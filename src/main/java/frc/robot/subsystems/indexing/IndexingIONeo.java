package frc.robot.subsystems.indexing;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class IndexingIONeo implements IndexingIO {

  private SparkMax indexMotor;

  public IndexingIONeo() {
    indexMotor = new SparkMax(0, MotorType.kBrushless);
  }

  public void run(double value) {
    indexMotor.set(value);
  }
}
