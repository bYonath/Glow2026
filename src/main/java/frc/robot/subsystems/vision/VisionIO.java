package frc.robot.subsystems.vision;

import org.littletonrobotics.junction.AutoLog;

public interface VisionIO {

    @AutoLog
    public static class VisionValues
    {
        double tx = 0;
        double ty = 0;
    }

    public default void updateValues(){}
    
}
