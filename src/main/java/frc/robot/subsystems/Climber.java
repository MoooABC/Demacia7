package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import spikeslib.control.ClosedLoopSettings;
import spikeslib.motors.unified.ControlType;

import java.net.PortUnreachableException;

public class Climber extends SubsystemBase {

    public enum switchLimits {
        RIGHT_TOP, LEFT_TOP, RIGHT_BOTTOM, LEFT_BOTTOM
    }
    private final RightTelescopicArm rightArm;
    private final LeftTelescopicArm leftArm;

    private static Climber instance;

    public static Climber getInstance() {
        if (instance == null) {
            instance = new Climber(RightTelescopicArm.getInstance(), LeftTelescopicArm.getInstance());
        }
        return instance;
    }

    private Climber(RightTelescopicArm rightArm, LeftTelescopicArm leftArm) {
        this.leftArm = leftArm;
        this.rightArm = rightArm;
    }

    public void set(double rightArmSpeed, double leftArmSpeed) {
        rightArm.set(ControlType.DUTY_CYCLE, rightArmSpeed);
        leftArm.set(ControlType.DUTY_CYCLE, leftArmSpeed);
    }

    public void setClosedLoopSettings(ClosedLoopSettings rightArmSettings, ClosedLoopSettings leftArmSettings) {
        rightArm.setClosedLoopSettings(rightArmSettings);
        leftArm.setClosedLoopSettings(leftArmSettings);
    }

    public void stop() {
        rightArm.stop();
        leftArm.stop();
    }

    public boolean getSwitchLimit(switchLimits position) {
        boolean isPressed;
        switch (position) {
            case LEFT_TOP -> isPressed = leftArm.getTopSwitchLimit();
            case LEFT_BOTTOM -> isPressed = leftArm.getBottomSwitchLimit();
            case RIGHT_TOP -> isPressed = rightArm.getTopSwitchLimit();
            case RIGHT_BOTTOM -> isPressed = rightArm.getBottomSwitchLimit();
            default -> isPressed = false;
        }
        return isPressed;
    }
}