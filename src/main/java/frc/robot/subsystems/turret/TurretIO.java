package frc.robot.subsystems.turret;

public interface TurretIO {
    
    public default void runTurret()
    {
        System.out.println("Running Turret");
    }

    public default double getAngle()
    {
        return 0.0;
    }
}
