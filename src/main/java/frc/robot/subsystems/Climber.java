package frc.robot.subsystems;

import com.ctre.phoenix6.CANBus;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;
import spikeslib.control.ClosedLoopSettings;
import spikeslib.motors.TalonFXWrapper;
import spikeslib.motors.unified.ControlType;

public class Climber extends SubsystemBase {

    public enum switchLimits {
        RIGHT_TOP, LEFT_TOP, RIGHT_BOTTOM, LEFT_BOTTOM
    }

    private static TelescopicArm rightArm;
    private static TelescopicArm leftArm;

    private static Climber instance;

    public static Climber getInstance() {
        if (instance == null) {
            instance = new Climber(getRightArm(), getLeftArm());

        }
        return instance;
    }

    public static TelescopicArm getRightArm() {
        if (rightArm == null) {
            rightArm = new TelescopicArm("right arm", new TalonFXWrapper(RobotMap.CAN.RIGHT_TELESCOPIC_ARM_MOTOR_ID, new CANBus("")),
                    new DigitalInput(RobotMap.CAN.RIGHT_TELESCOPIC_ARM_TOP_SWITCH_LIMIT_ID),
                    new DigitalInput(RobotMap.CAN.RIGHT_TELESCOPIC_ARM_BOTTOM_SWITCH_LIMIT_ID));

        }
        return rightArm;
    }

    public static TelescopicArm getLeftArm() {
        if (rightArm == null) {
            leftArm = new TelescopicArm("left arm", new TalonFXWrapper(RobotMap.CAN.LEFT_TELESCOPIC_ARM_MOTOR_ID, new CANBus("")),
                    new DigitalInput(RobotMap.CAN.LEFT_TELESCOPIC_ARM_TOP_SWITCH_LIMIT_ID),
                    new DigitalInput(RobotMap.CAN.LEFT_TELESCOPIC_ARM_BOTTOM_SWITCH_LIMIT_ID));

        }
        return rightArm;
    }

    private Climber(TelescopicArm rightArm, TelescopicArm leftArm) {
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

    public static boolean getSwitchLimit(switchLimits position) {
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