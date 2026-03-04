// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import com.pathplanner.lib.auto.AutoBuilder;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandGenericHID;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.commands.ClimbCommands;
import frc.robot.commands.DriveCommands;
import frc.robot.commands.IndexingCommands;
import frc.robot.commands.IntakeCommands;
import frc.robot.commands.TurretCommands;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.climb.Climb;
import frc.robot.subsystems.climb.ClimbIO;
import frc.robot.subsystems.climb.ClimbIOKraken;
import frc.robot.subsystems.climb.ClimbIOSim;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIOPigeon2;
import frc.robot.subsystems.drive.ModuleIO;
import frc.robot.subsystems.drive.ModuleIOSim;
import frc.robot.subsystems.drive.ModuleIOTalonFX;
import frc.robot.subsystems.indexing.Indexing;
import frc.robot.subsystems.indexing.IndexingConstants;
import frc.robot.subsystems.indexing.IndexingIO;
import frc.robot.subsystems.indexing.IndexingIONeo;
import frc.robot.subsystems.indexing.IndexingIOSim;
import frc.robot.subsystems.indexing.aggitationbar.AggitationBar;
import frc.robot.subsystems.indexing.aggitationbar.AggitationIO;
import frc.robot.subsystems.indexing.aggitationbar.AggitationIOKraken;
import frc.robot.subsystems.indexing.aggitationbar.AggitationIOSim;
import frc.robot.subsystems.intake.arm.IntakeArm;
import frc.robot.subsystems.intake.arm.IntakeArmIO;
import frc.robot.subsystems.intake.arm.IntakeArmIONeo;
import frc.robot.subsystems.intake.arm.IntakeArmIOSim;
import frc.robot.subsystems.intake.roller.IntakeRoller;
import frc.robot.subsystems.intake.roller.IntakeRollerIO;
import frc.robot.subsystems.intake.roller.IntakeRollerNeo;
import frc.robot.subsystems.intake.roller.IntakeRollerSim;
import frc.robot.subsystems.turret.Turret;
import frc.robot.subsystems.turret.TurretIO;
import frc.robot.subsystems.turret.TurretIONeo;
import frc.robot.subsystems.turret.TurretIOSim;
import frc.robot.util.LimelightHelpers;
import frc.robot.util.LoggedTunableNumber;
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // Subsystems
  private final Drive drive;

  // Intake
  private final IntakeArm intakeArm;
  private final IntakeRoller intakeRoller;

  private final Turret turret;
  private final Indexing indexing;

  private final AggitationBar aggitationBar;

  private final Climb climb;

  // Commands

  // Indexer
  private Command ActiveIndexer;
  private Command IdleIndexer;

  private Command IndexerRollerThing;

  // Intake Roller
  private Command ActiveIntakeRoller;
  private Command ReverseIntakeRoller;
  private Command IdleIntakeRoller;

  // IntakeArm
  private Command ManualIntakeArmForward;
  private Command ManualIntakeArmBackward;
  private Command IdleIntakeArm;

  private Command IntakeActive;
  private Command IntakeStowed;

  // Turret
  private Command IdleTurret;
  private Command ManualTurretLeft;
  private Command ManualTurretRight;
  private Command ShootTurret;

  public Command FurryTurretUwUOwO;

  private Command UpTurret;
  private Command DownTurret;

  private Command UpClimb;
  private Command DownClimb;
  private Command IdleClimb;

  private Command ClimbReady;
  private Command ClimbActive;

  // Controller
  private final CommandXboxController controller = new CommandXboxController(0);
  private final CommandGenericHID buttonbox = new CommandGenericHID(1);

  // Dashboard inputs
  private final LoggedDashboardChooser<Command> autoChooser;
  private LoggedTunableNumber shooterSpeed = new LoggedTunableNumber("Shooter/Run_Value", 0.1);

  private boolean idiotProofShoot = false;

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {

    switch (Constants.currentMode) {
      case REAL:
        // Real robot, instantiate hardware IO implementations
        // ModuleIOTalonFX is intended for modules with TalonFX drive, TalonFX turn, and
        // a CANcoder
        drive =
            new Drive(
                new GyroIOPigeon2(),
                new ModuleIOTalonFX(TunerConstants.FrontLeft),
                new ModuleIOTalonFX(TunerConstants.FrontRight),
                new ModuleIOTalonFX(TunerConstants.BackLeft),
                new ModuleIOTalonFX(TunerConstants.BackRight));
        indexing = new Indexing(new IndexingIONeo());
        intakeArm = new IntakeArm(new IntakeArmIONeo());
        intakeRoller = new IntakeRoller(new IntakeRollerNeo());
        turret = new Turret(new TurretIONeo());
        aggitationBar = new AggitationBar(new AggitationIOKraken());
        climb = new Climb(new ClimbIOKraken());

        break;

      case SIM:
        // Sim robot, instantiate physics sim IO implementations
        drive =
            new Drive(
                new GyroIO() {},
                new ModuleIOSim(TunerConstants.FrontLeft),
                new ModuleIOSim(TunerConstants.FrontRight),
                new ModuleIOSim(TunerConstants.BackLeft),
                new ModuleIOSim(TunerConstants.BackRight));

        indexing = new Indexing(new IndexingIOSim());

        intakeArm = new IntakeArm(new IntakeArmIOSim());
        intakeRoller = new IntakeRoller(new IntakeRollerSim());

        aggitationBar = new AggitationBar(new AggitationIOSim());

        turret = new Turret(new TurretIOSim());

        climb = new Climb(new ClimbIOSim());

        break;

      default:
        // Replayed robot, disable IO implementations
        drive =
            new Drive(
                new GyroIO() {},
                new ModuleIO() {},
                new ModuleIO() {},
                new ModuleIO() {},
                new ModuleIO() {});

        intakeArm = new IntakeArm(new IntakeArmIO() {});
        intakeRoller = new IntakeRoller(new IntakeRollerIO() {});

        indexing = new Indexing(new IndexingIO() {});
        aggitationBar = new AggitationBar(new AggitationIO() {});

        turret = new Turret(new TurretIO() {});

        climb = new Climb(new ClimbIO() {});

        break;
    }

    // Create Commands (I may remove these lol)

    // Indexer
    IdleIndexer = IndexingCommands.runIndexer(indexing, 0.0);
    ActiveIndexer = IndexingCommands.runIndexer(indexing, IndexingConstants.INDEXING_RUN_VALUE);

    // IndexerRollerThing = IndexingCommands.runAggitator(aggitationBar, 0.3);

    // Intake (separate the roller into a separate subsystem)
    ActiveIntakeRoller = IntakeCommands.runIntakeRoller(intakeRoller, -0.75);
    ReverseIntakeRoller = IntakeCommands.runIntakeRoller(intakeRoller, 0.75);
    IdleIntakeRoller = IntakeCommands.runIntakeRoller(intakeRoller, 0);

    // Turret
    IdleTurret = TurretCommands.idleTurret(turret);
    ManualTurretLeft = TurretCommands.manualTurret(turret, 0.2);
    ManualTurretRight = TurretCommands.manualTurret(turret, -0.2);
    // TargetTurret = TurretCommands.targetAngle(turret);

    ManualIntakeArmBackward = IntakeCommands.manualRotateIntake(intakeArm, 0.1);
    ManualIntakeArmForward = IntakeCommands.manualRotateIntake(intakeArm, -0.1);
    IdleIntakeArm = IntakeCommands.manualRotateIntake(intakeArm, 0);

    IntakeActive = IntakeCommands.rotateIntake(intakeArm, -111.26953125);
    IntakeStowed = IntakeCommands.rotateIntake(intakeArm, -418.37890625);

    // Shoot turret commands
    ShootTurret = TurretCommands.shootTurret(turret, shooterSpeed.getAsDouble());

    // Turret angle stuffs
    UpTurret = TurretCommands.angleTurret(turret, 0.05);
    DownTurret = TurretCommands.angleTurret(turret, -0.05);

    UpClimb = ClimbCommands.runClimb(climb, 1);
    DownClimb = ClimbCommands.runClimb(climb, -1);
    IdleClimb = ClimbCommands.runClimb(climb, 0);
    ClimbReady = ClimbCommands.climbToSetpoint(climb, 80);

    FurryTurretUwUOwO = TurretCommands.targetSetpoint(turret, 0);

    // Set Default commands
    indexing.setDefaultCommand(IdleIndexer);
    aggitationBar.setDefaultCommand(IndexingCommands.runAggitator(aggitationBar, -0.1));

    intakeArm.setDefaultCommand(IdleIntakeArm);
    intakeRoller.setDefaultCommand(IdleIntakeRoller);

    turret.setDefaultCommand(IdleTurret);

    climb.setDefaultCommand(IdleClimb);

    // Set up auto routines
    autoChooser = new LoggedDashboardChooser<>("Auto Choices", AutoBuilder.buildAutoChooser());

    // Set up SysId routines
    autoChooser.addOption(
        "Drive Wheel Radius Characterization", DriveCommands.wheelRadiusCharacterization(drive));
    autoChooser.addOption(
        "Drive Simple FF Characterization", DriveCommands.feedforwardCharacterization(drive));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Forward)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Reverse)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    autoChooser.addOption(
        "Drive SysId (Dynamic Forward)", drive.sysIdDynamic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Dynamic Reverse)", drive.sysIdDynamic(SysIdRoutine.Direction.kReverse));

    // Configure the button bindings
    configureButtonBindings();
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    // Default command, normal field-relative drive
    drive.setDefaultCommand(
        DriveCommands.joystickDrive(
            drive,
            () -> -controller.getLeftY(),
            () -> -controller.getLeftX(),
            () -> -controller.getRightX()));

    // Setpoint drive test command button thing
    controller
        .y()
        .whileTrue(
            DriveCommands.pointDrive(
                drive,
                drive.getPose(),
                LimelightHelpers.getBotPose2d(Constants.DrivetrainLimelight)));

    controller.rightBumper().whileTrue(ManualTurretLeft);
    controller.leftBumper().whileTrue(ManualTurretRight);

    controller.x().whileTrue(UpTurret);
    controller.b().whileTrue(DownTurret);

    // controller.leftBumper().whileTrue(ReverseIntakeRoller);
    // controller.rightBumper().whileTrue(ActiveIntakeRoller);

    controller.leftTrigger().whileTrue(ActiveIndexer);
    // controller.rightTrigger().whileTrue(ShootTurret);
    controller.rightTrigger(0.1).whileTrue(TurretCommands.shootTurret(turret, 0.5));
    controller.rightTrigger(0.2).whileTrue(TurretCommands.shootTurret(turret, 0.5));
    controller.rightTrigger(0.3).whileTrue(TurretCommands.shootTurret(turret, 0.10));
    controller.rightTrigger(0.4).whileTrue(TurretCommands.shootTurret(turret, 0.15));
    controller.rightTrigger(0.5).whileTrue(TurretCommands.shootTurret(turret, 0.20));
    controller.rightTrigger(0.6).whileTrue(TurretCommands.shootTurret(turret, 0.25));
    controller.rightTrigger(0.7).whileTrue(TurretCommands.shootTurret(turret, 0.30));
    controller.rightTrigger(0.8).whileTrue(TurretCommands.shootTurret(turret, 0.35));
    controller.rightTrigger(0.9).whileTrue(TurretCommands.shootTurret(turret, 0.4));
    controller.rightTrigger(1).whileTrue(TurretCommands.shootTurret(turret, 45));

    // buttonbox
    //     .button(Constants.INTAKE_STOW)
    //     .whileTrue(
    //         Commands.run(
    //             () -> {
    //               intakeArm.run(-0.5);
    //             },
    //             intakeArm));
    // buttonbox
    //     .button(Constants.INTAKE_DEPLOY)
    //     .whileTrue(
    //         Commands.run(
    //             () -> {
    //               intakeArm.run(0.3);
    //             },
    //             intakeArm));

    buttonbox.button(Constants.INTAKE_STOW).whileTrue(IntakeStowed);
    buttonbox.button(Constants.INTAKE_DEPLOY).whileTrue(IntakeActive);

    buttonbox.button(Constants.SHOOTER_FERR).whileTrue(FurryTurretUwUOwO);

    buttonbox
        .button(Constants.INTAKE_IN)
        .whileTrue(
            Commands.run(
                () -> {
                  intakeRoller.run(-0.8);
                },
                intakeRoller));

    buttonbox
        .button(Constants.INTAKE_OUT)
        .whileTrue(
            Commands.run(
                () -> {
                  intakeRoller.run(0.8);
                },
                intakeRoller));

    buttonbox.button(Constants.CLIMB_ACTIVATE).whileTrue(UpClimb);
    buttonbox.button(Constants.CLIMB_READY).whileTrue(DownClimb);

    buttonbox
        .button(Constants.TRANS_FEED)
        .whileTrue(
            Commands.run(
                () -> {
                  if (idiotProofShoot) {
                    indexing.run(IndexingConstants.INDEXING_RUN_VALUE);
                    System.out.println("Rahh");
                  } else {
                    indexing.run(0);
                  }
                },
                indexing));

    buttonbox
        .button(Constants.TRANS_REV)
        .whileTrue(
            Commands.run(
                () -> {
                  indexing.run(-IndexingConstants.INDEXING_RUN_VALUE);
                },
                indexing));

    buttonbox
        .button(Constants.SHOOTER_SHOOT)
        .whileTrue(
            Commands.run(
                () -> {
                  idiotProofShoot = true;
                  turret.shoot(1);
                },
                turret));

    buttonbox
        .button(Constants.SHOOTER_SHOOT)
        .whileFalse(
            Commands.run(
                () -> {
                  idiotProofShoot = false;
                  turret.shoot(0);
                },
                turret));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.get();
  }
}
