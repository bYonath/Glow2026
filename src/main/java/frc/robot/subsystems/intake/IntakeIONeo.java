package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.Logger;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.Encoder;
import frc.robot.Constants;
import frc.robot.util.LoggedTunableNumber;

public class IntakeIONeo implements IntakeIO 
{

    private Encoder IntakeEncoder;
    private SparkMax IntakeMotor;

    private PIDController IntakePID;

    private LoggedTunableNumber IntakeP = new LoggedTunableNumber("IntakeP/", Constants.INTAKE_PID.kP());
    private LoggedTunableNumber IntakeI = new LoggedTunableNumber("IntakeI/", Constants.INTAKE_PID.kI());
    private LoggedTunableNumber IntakeD = new LoggedTunableNumber("IntakeD/", Constants.INTAKE_PID.kD());

    public IntakeIONeo()
    {
        IntakeEncoder = new Encoder(0, 1);
        IntakeMotor = new SparkMax(0, MotorType.kBrushless);

        IntakePID = new PIDController(
            IntakeP.getAsDouble(), 
            IntakeI.getAsDouble(), 
            IntakeD.getAsDouble());
    }

    public void run(double value)
    {
        IntakeMotor.set(value);
    }

    public void runSetpoint(double target)
    {

        double speedMult;
        double currentPos = IntakeEncoder.get();

        if(currentPos > target)
        {
            speedMult = -0.3;
        }
        else
        {
            speedMult = 0.3;
        }

        double output = IntakePID.calculate(currentPos, target);

        IntakeMotor.set(output);
    }

    public void log()
    {
        Logger.recordOutput("Intake Motor Speed: ", IntakeMotor.get());
    }

    // Need to configure networktables tuning stuff
    public void updateValues()
    {
        //IntakeP.ifChanged(hashCode(), null, null);
    }

}
