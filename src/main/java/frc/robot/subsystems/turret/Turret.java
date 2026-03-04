// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.util.LoggedTunableNumber;

public class Turret extends SubsystemBase {

  private TurretIO turret;
  private double Tx;
  private double Ty;

  private PIDController turretPID;

  private LoggedTunableNumber turretP;
  private LoggedTunableNumber turretI;
  private LoggedTunableNumber turretD;

  /** Creates a new Turret. */
  public Turret(TurretIO turret) {
    this.turret = turret;

    turretP = new LoggedTunableNumber("Turret/kP", 0.01);
    turretI = new LoggedTunableNumber("Turret/kI", 0.0);
    turretD = new LoggedTunableNumber("Turret/kD", 0.0);

    turretPID =
        new PIDController(turretP.getAsDouble(), turretI.getAsDouble(), turretD.getAsDouble());
  }

  public void rotate(double value) {
    turret.rotate(value);
  }

  public void shoot(double value) {
    turret.shoot(value);
  }

  public void angle(double value) {
    turret.angle(value);
  }

  // public void run(double rotateValue, double shootValue) {
  //   turret.rotate(rotateValue);
  //   turret.shoot(shootValue);
  // }

  public void idleTurret() {
    turret.idle();
  }

  // Compute stuff (found this off youtube)
  // remind me to actually get the stuff lmao
  // Study Trig functions and calculations this week
  // I need them for physics even lmao
  public double getDistance() {
    double angleToGoalDegrees = Constants.LIMELIGHT_ANGLE + getTy();
    double angleToGoalRadians = Math.toRadians(angleToGoalDegrees);

    return (Constants.GOAL_HEIGHT - Constants.LIMELIGHT_TURRET_HEIGHT)
        / Math.tan(angleToGoalRadians);
  }
  // Hopefully calculates the target angle
  public double getTargetAngle() {
    double distance = getDistance();
    double txRad = Math.toRadians(getTx());

    double targetX = distance * Math.sin(txRad);
    double targetY = distance * Math.cos(txRad);

    return Math.atan2(targetY, targetX);
  }

  // Rotate turret to target
  public void rotateToTarget() {
    double currentAngle = turret.getTurretAngle();
    double targetAngle = getTargetAngle();

    double output = turretPID.calculate(currentAngle, targetAngle);

    // Please add a thing here that specifies a limit to the
    // turret if it goes past the thing
    // if (currentAngle < targetAngle) {
    //   rotate(output);
    // } else {
    //   rotate(output);
    // }
    rotate(output * 0.1);
  }

  public void rotateToSetpoint(double targetAngle) {
    double currentAngle = turret.getTurretAngle();

    double output = turretPID.calculate(currentAngle, targetAngle);

    // if (currentAngle < targetAngle) {
    //   rotate(output * 0.1);
    // } else {
    //   rotate(output * 0.1);
    // }
    rotate(output * 0.1);
  }

  // Shooter angle stuff will go here as well
  public double getTx() {
    return turret.getTx();
  }

  public double getTy() {
    return turret.getTx();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    turret.log();
    turret.updateValues();

    // Change PID values in case the dashboard number changes
    LoggedTunableNumber.ifChanged(
        hashCode(),
        (values) -> turretPID.setPID(values[0], values[1], values[2]),
        turretP,
        turretI,
        turretD);

    // Publish stuff to the smartdashboard
    SmartDashboard.putNumber("Turret Angle", turret.getTurretAngle());
    SmartDashboard.putNumber("Angler Angle", turret.getAnglerAngle());
    SmartDashboard.putNumber("Distance", getDistance());
    SmartDashboard.putNumber("TX", getTx());
    SmartDashboard.putNumber("TY", getTy());
  }
}
