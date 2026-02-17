package frc.robot.subsystems.intake.roller;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class IntakeRollerNeo implements IntakeRollerIO{

    private SparkFlex IntakeRollerMotor;

    public IntakeRollerNeo()
    {
        IntakeRollerMotor = new SparkFlex(19, MotorType.kBrushless);
    }

    public void run(double value)
    {
        IntakeRollerMotor.set(value);
    }

}
