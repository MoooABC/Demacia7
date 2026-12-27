//package frc.robot.subsystems;
//
//import com.ctre.phoenix6.CANBus;
//import edu.wpi.first.wpilibj.DigitalInput;
//import frc.robot.RobotMap;
//import spikeslib.commandbased.motored.MotoredSubsystem;
//import spikeslib.motors.TalonFXWrapper;
//import spikeslib.motors.unified.SetpointType;
//
//public class RightTelescopicArm extends MotoredSubsystem {
//
//    private final TalonFXWrapper motor;
//    private final DigitalInput topLimitSwitch;
//    private final DigitalInput bottomLimitSwitch;
//
//    private static RightTelescopicArm instance;
//
//    public static RightTelescopicArm getInstance() {
//        if (instance == null) {
//            instance = new RightTelescopicArm(new TalonFXWrapper(RobotMap.CAN.RIGHT_TELESCOPIC_ARM_MOTOR_ID, new CANBus("")),
//                    new DigitalInput(RobotMap.CAN.RIGHT_TELESCOPIC_ARM_TOP_BOTTOM_SWITCH_LIMIT_ID),
//                    new DigitalInput(RobotMap.CAN.RIGHT_TELESCOPIC_ARM_TOP_BOTTOM_SWITCH_LIMIT_ID));
//        }
//        return instance;
//    }
//
//    private RightTelescopicArm(TalonFXWrapper motor, DigitalInput topLimitSwitch, DigitalInput bottomLimitSwitch) {
//        super("climber", true, motor);
//
//        this.motor = motor;
//        this.topLimitSwitch = topLimitSwitch;
//        this.bottomLimitSwitch = bottomLimitSwitch;
//    }
//
//    public double getCurrentRight() {
//        return motor.get(SetpointType.CURRENT);
//    }
//
//    public boolean getTopSwitchLimit() {
//        return topLimitSwitch.get();
//    }
//
//    public boolean getBottomSwitchLimit() {
//        return bottomLimitSwitch.get();
//    }
//}
