package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.Logger;
import org.littletonrobotics.junction.mechanism.LoggedMechanism2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismLigament2d;
import org.littletonrobotics.junction.mechanism.LoggedMechanismRoot2d;

import edu.wpi.first.math.controller.PIDController;
import frc.robot.Constants;
import frc.robot.util.LoggedTunableNumber;

public class IntakeIOSim implements IntakeIO {

  private LoggedMechanism2d intakeMech;
  private LoggedMechanismLigament2d intakeArmThing;
  private LoggedMechanismRoot2d intakeRoot;

  private LoggedTunableNumber IntakeP =
      new LoggedTunableNumber("Intake/kP", Constants.INTAKE_PID.kP());
  private LoggedTunableNumber IntakeI =
      new LoggedTunableNumber("Intake/kI", Constants.INTAKE_PID.kI());
  private LoggedTunableNumber IntakeD =
      new LoggedTunableNumber("Intake/kD", Constants.INTAKE_PID.kD());

  private PIDController IntakePID;

  public IntakeIOSim() {
    intakeMech = new LoggedMechanism2d(3, 3);
    intakeRoot = intakeMech.getRoot("intake_root", 2, 0);

    intakeArmThing = intakeRoot.append(new LoggedMechanismLigament2d("Intake Arm", 0.35, 90));

    IntakePID = new PIDController(0, 0, 0);

    Logger.recordOutput("intake mechanism", intakeMech);
  }

  public void run() {
    intakeArmThing.setAngle(10);
  }

  public void log() {
    Logger.recordOutput("intake mechanism", intakeMech);
  }

  public void updateValues()
  {
    LoggedTunableNumber.ifChanged(hashCode(), thing->
      IntakePID.setPID(thing[0], thing[1], thing[2]), 
      IntakeP, IntakeI, IntakeD);
  }
}
