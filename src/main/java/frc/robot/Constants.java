// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always "real" when running
 * on a roboRIO. Change the value of "simMode" to switch between "sim" (physics sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }

  // I need c structs in Java, please give them to me b/c i need
  // data storage thingies
  public record Gains(double kP, double kI, double kD) {}

  // Button Stuffs
  public static final int CLIMB_READY = 1;
  public static final int CLIMB_ACTIVATE = 9;
  public static final int INTAKE_STOW = 25;
  public static final int INTAKE_DEPLOY = 17;
  public static final int INTAKE_IN = 19;
  public static final int INTAKE_OUT = 30;
  public static final int TRANS_FEED = 24;
  public static final int TRANS_REV = 28;
  public static final int SHOOTER_FERR = 2;
  public static final int SHOOTER_SHOOT = 10;

  public static final double GOAL_HEIGHT = 0;

  // Tuning stuffs
  public static final boolean tuningMode = true;

  // Limelights (Vision Constants as well)
  public static final String DrivetrainLimelight = "limelight-drive";
  public static final String TurretLimelight = "limelight-turret";

  // PID values (For Drivetrain)
  public static final double DRIVE_P = 0.01;
  public static final double DRIVE_I = 0.0;
  public static final double DRIVE_D = 0.1;

  // I wanna be cool!

  // Turret Constants
  public static final int TURRET_MOTOR_ID = 23;
  public static final int TURRET_SHOOT_MOTOR_ID = 20;
  // Gear Stuffs
  public static final int TURRET_MAIN_GEAR = 240;
  public static final int TURRET_ENCODER_GEAR = 20;
  // Offset
  public static final double TURRET_OFFSET = 189.2578125;
  // Limelight Turret Height
  public static final double LIMELIGHT_TURRET_HEIGHT = 38.1;
  public static final double LIMELIGHT_ANGLE = 5;

  // Turret PID?
  public static final Gains TURRET_PID = new Gains(0.0, 0.0, 0.0);

  public static final int TURRET_ENCODER_PORT = 1;
  public static final int SHOOTER_ENCODER_PORT = 2;

  // Intake Constants
  public static final Gains INTAKE_PID = new Gains(0.0, 0.0, 0.0);

  public static final int INTAKE_ENCODER_PORT = 0;

  public static final double INTAKE_OFFSET = 0;
  public static final double INTAKE_RUN_VALUE = 0.3;
}
