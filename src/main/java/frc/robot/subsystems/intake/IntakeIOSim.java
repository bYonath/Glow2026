package frc.robot.subsystems.intake;

import com.revrobotics.sim.SparkMaxSim;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import frc.robot.Constants;
import frc.robot.util.LoggedTunableNumber;
import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.mechanism.LoggedMechanism2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismLigament2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismRoot2d;

public class IntakeIOSim implements IntakeIO {

  private LoggedMechanism2d intakeMech;
  private LoggedMechanismLigament2d intakeArmThing;
  private LoggedMechanismRoot2d intakeRoot;

  // private LoggedTunableNumber IntakeP =
  //     new LoggedTunableNumber("Intake/kP", Constants.INTAKE_PID.kP());
  // private LoggedTunableNumber IntakeI =
  //     new LoggedTunableNumber("Intake/kI", Constants.INTAKE_PID.kI());
  // private LoggedTunableNumber IntakeD =
  //     new LoggedTunableNumber("Intake/kD", Constants.INTAKE_PID.kD());

  private LoggedTunableNumber SimIntakePosX = new LoggedTunableNumber("Intake/SimPosX", 1.2);
  private LoggedTunableNumber SimIntakePosY = new LoggedTunableNumber("Intake/SimPosY", 0.2);

  private SparkMax intakeMotor;
  private SparkMaxSim intakeMotorSim;

  public IntakeIOSim() {
    intakeMech = new LoggedMechanism2d(3, 3);
    intakeRoot =
        intakeMech.getRoot("intake_root", SimIntakePosX.getAsDouble(), SimIntakePosY.getAsDouble());

    intakeArmThing = intakeRoot.append(new LoggedMechanismLigament2d("Intake Arm", 0.35, 90));

    intakeMotor = new SparkMax(0, MotorType.kBrushless);
    // intakeMotorSim = new SparkMaxSim(intakeMotor, new DCMotorSim(Plant, null, null));

    Logger.recordOutput("intake mechanism", intakeMech);
  }

  public void run() {
    intakeArmThing.setAngle(10);
  }

  public void log() {
    Logger.recordOutput("intake mechanism", intakeMech);
  }

  public void updateValues() {
    LoggedTunableNumber.ifChanged(
        hashCode(), pos -> intakeRoot.setPosition(pos[0], pos[1]), SimIntakePosX, SimIntakePosY);
  }
}
