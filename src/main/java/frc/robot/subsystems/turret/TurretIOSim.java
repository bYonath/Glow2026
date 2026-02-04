package frc.robot.subsystems.turret;

import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismObject2d;

public class TurretIOSim implements TurretIO 
{

    private Mechanism2d turret;

    public TurretIOSim()
    {
         turret = new Mechanism2d(3, 3);
    }

}
