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

  // Tuning stuffs
  public static final boolean tuningMode = true;

  // Limelights (Vision Constants as well)
  public static final String DrivetrainLimelight = "drive-limelight";
  public static final String TurretLimelight = "turret-limelight";

  // PID values (For Drivetrain)
  public static final double DRIVE_P = 0.01;
  public static final double DRIVE_I = 0.0;
  public static final double DRIVE_D = 0.1;

  // I wanna be cool!

  // Turret Constants
  public static final int TURRET_MOTOR_ID = 0;
  public static final int TURRET_SHOOT_MOTOR_ID = 0;
  // Turret PID?
  public static final Gains TURRET_PID = new Gains(0.0, 0.0, 0.0);

  // Intake Constants
  public static final Gains INTAKE_PID = new Gains(0.0, 0.0, 0.0);
}
