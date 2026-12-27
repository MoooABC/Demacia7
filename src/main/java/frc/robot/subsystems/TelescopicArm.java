package frc.robot.subsystems;

import edu.wpi.first.wpilibj.DigitalInput;
import spikeslib.commandbased.motored.MotoredSubsystem;
import spikeslib.motors.TalonFXWrapper;
import spikeslib.motors.unified.ControlType;
import spikeslib.motors.unified.SetpointType;

public class TelescopicArm extends MotoredSubsystem {


    private final TalonFXWrapper motor;
    private final DigitalInput topLimitSwitch;
    private final DigitalInput bottomLimitSwitch;

    public TelescopicArm(String armName, TalonFXWrapper motor, DigitalInput topLimitSwitch, DigitalInput bottomLimitSwitch) {
        super(armName, true, motor);

        this.motor = motor;
        this.topLimitSwitch = topLimitSwitch;
        this.bottomLimitSwitch = bottomLimitSwitch;
    }

    public boolean getTopSwitchLimit() {
        return topLimitSwitch.get();
    }

    public boolean getBottomSwitchLimit() {
        return bottomLimitSwitch.get();
    }

    public double getVelocity() { return motor.get(SetpointType.VELOCITY);}
}
