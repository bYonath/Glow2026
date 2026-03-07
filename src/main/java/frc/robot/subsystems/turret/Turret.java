// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.SimpleMotorFeedforward;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.util.LimelightHelpers;
import frc.robot.util.LoggedTunableNumber;

public class Turret extends SubsystemBase {

  private TurretIO turret;
  private double Tx;
  private double Ty;

  private PIDController turretPID;

  private SimpleMotorFeedforward shooterFeedForward;
  private PIDController shooterPID;

  private LoggedTunableNumber turretP;
  private LoggedTunableNumber turretI;
  private LoggedTunableNumber turretD;

  private LoggedTunableNumber shooterP;
  private LoggedTunableNumber shooterI;
  private LoggedTunableNumber shooterD;

  private LoggedTunableNumber shooterS;
  private LoggedTunableNumber shooterV;
  private LoggedTunableNumber shooterA;

  /** Creates a new Turret. */
  public Turret(TurretIO turret) {
    this.turret = turret;

    turretP = new LoggedTunableNumber("Turret/kP", 0.02);
    turretI = new LoggedTunableNumber("Turret/kI", 0.0);
    turretD = new LoggedTunableNumber("Turret/kD", 0.0);

    shooterP = new LoggedTunableNumber("Shooter/kP", 0.01);
    shooterI = new LoggedTunableNumber("Shooter/kI", 0.0);
    shooterD = new LoggedTunableNumber("Shooter/kD", 0.0);

    shooterS = new LoggedTunableNumber("Shooter/kS", 0.0);
    shooterV = new LoggedTunableNumber("Shooter/kV", 0.01);
    shooterA = new LoggedTunableNumber("Shooter/kA", 0.0);

    turretPID =
        new PIDController(turretP.getAsDouble(), turretI.getAsDouble(), turretD.getAsDouble());

    shooterPID =
        new PIDController(shooterP.getAsDouble(), shooterI.getAsDouble(), shooterD.getAsDouble());

    shooterFeedForward =
        new SimpleMotorFeedforward(
            shooterS.getAsDouble(), shooterV.getAsDouble(), shooterA.getAsDouble());
  }

  public void rotate(double value) {
    // Should work with the limits and stuff
    // if ((value > 0 && turret.getTurretAngle() > 150)
    //     && !(value < 0 && turret.getTurretAngle() < -120)) {
    //   turret.rotate(0);
    // } else if ((value < 0 && turret.getTurretAngle() < -120)
    //     && !(value > 0 && turret.getTurretAngle() > 150)) {
    //   turret.rotate(0);
    // } else {
    //   turret.rotate(value);
    // }
    turret.rotate(value);
  }

  public void shoot(double value) {
    turret.shoot(value);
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
    // double angleToGoalDegrees = Constants.LIMELIGHT_ANGLE + getTy();
    // double angleToGoalRadians = Math.toRadians(angleToGoalDegrees);

    // return (20 - Constants.LIMELIGHT_TURRET_HEIGHT) / Math.tan(angleToGoalRadians);
    Rotation2d angleToGoal =
        Rotation2d.fromDegrees(Constants.LIMELIGHT_ANGLE)
            .plus(Rotation2d.fromDegrees(LimelightHelpers.getTX(Constants.TurretLimelight)));

    double distance =
        (Constants.GOAL_HEIGHT - Constants.LIMELIGHT_TURRET_HEIGHT / angleToGoal.getTan());

    return distance;
    // Gon put the new code here to test stuffs lol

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
    double currentAngle = Units.degreesToRadians(turret.getTurretAngle());
    double targetAngle = getTargetAngle();

    double output = turretPID.calculate(currentAngle, targetAngle);

    rotate(output);

    // if ((output > 0 && turret.getTurretAngle() > 50)
    //     && !(output < 0 && turret.getTurretAngle() < -50)) {
    //   turret.rotate(0);
    // } else if ((output < 0 && turret.getTurretAngle() < -50)
    //     && !(output > 0 && turret.getTurretAngle() > 50)) {
    //   turret.rotate(0);
    // } else {
    //   turret.rotate(output * 0.1);
    // }
  }

  public void rotateToSetpoint(double targetAngle) {
    double currentAngle = turret.getTurretAngle();

    double output = turretPID.calculate(currentAngle, targetAngle);

    rotate(output * 0.1);
  }

  public double calculateShooterSpeed() {
    double distance = getDistance();

    double xVel = (-(distance) / (Math.cos(30)));

    return 0.0;
  }

  public double getTurretAngle() {
    return turret.getTurretAngle();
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

    LoggedTunableNumber.ifChanged(
        hashCode(),
        (values) -> shooterPID.setPID(values[0], values[1], values[2]),
        shooterP,
        shooterI,
        shooterD);

    LoggedTunableNumber.ifChanged(
        hashCode(),
        (values) -> {
          shooterFeedForward.setKa(values[0]);
          shooterFeedForward.setKa(values[1]);
          shooterFeedForward.setKa(values[2]);
        },
        shooterA,
        shooterV,
        shooterS);

    // Publish stuff to the smartdashboard
    SmartDashboard.putNumber("Turret Current Angle", turret.getTurretAngle());
    SmartDashboard.putNumber(
        "Turret Current Angle (Rad)", Units.degreesToRadians(turret.getTurretAngle()));
    SmartDashboard.putNumber("Turret Target Angle", getTargetAngle());
    SmartDashboard.putNumber("Distance", getDistance());
    SmartDashboard.putNumber("TX", getTx());
    SmartDashboard.putNumber("TY", getTy());

    // SmartDashboard.putBoolean("Stuff Seen By The Camera", LimelightHelpers.)
  }
}
