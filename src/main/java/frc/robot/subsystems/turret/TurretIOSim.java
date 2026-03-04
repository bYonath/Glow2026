package frc.robot.subsystems.turret;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.sim.TalonFXSimState;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;

public class TurretIOSim implements TurretIO {

  // private Mechanism2d turret;

  private TalonFX turret_sim_fx;
  private DCMotorSim turretMotor;
  private double turretAngle;

  private TalonFXSimState turret_rotor_sim_state;

  public TurretIOSim() {
    // turret = new Mechanism2d(3, 3);
    turretMotor =
        new DCMotorSim(
            LinearSystemId.createDCMotorSystem(DCMotor.getKrakenX60(1), 0.001, 1),
            DCMotor.getKrakenX60(1));

    turret_sim_fx = new TalonFX(24);

    turret_rotor_sim_state = turret_sim_fx.getSimState();
    // Jumping was never an option : P
    turret_rotor_sim_state.setMotorType(TalonFXSimState.MotorType.KrakenX60);
  }

  public void rotate(double value) {}

  public void updateValues() {

    turret_rotor_sim_state.setSupplyVoltage(RobotController.getBatteryVoltage());

    var motorVoltage = turret_rotor_sim_state.getMotorVoltageMeasure();

    turretMotor.setInputVoltage(1);
    turretMotor.update(0.020);

    turret_rotor_sim_state.setRawRotorPosition(turretMotor.getAngularPosition().times(1));
    turret_rotor_sim_state.setRotorVelocity(turretMotor.getAngularVelocity().times(1));
  }
}
