package frc.robot.commands;

import frc.robot.subsystems.Climber;
import spikeslib.commandbased.motored.MoveMotoredSubsystemWithPID;
import spikeslib.control.FFController;
import spikeslib.control.FFSettings;
import spikeslib.control.PIDSettings;
import spikeslib.control.SetpointSettings;
import spikeslib.dashboard.RootNamespace;
import spikeslib.motors.unified.SetpointType;

import java.util.function.Supplier;

public class SetRightDown extends MoveMotoredSubsystemWithPID {

    private static final RootNamespace namespace = new RootNamespace("right down");

    private static final Supplier<PIDSettings> pidRight = namespace.addPIDNamespace("right pid", new PIDSettings(0, 0, 0, 0));
    private static final Supplier<FFSettings> ffRight = namespace.addFFNamespace("right feed forward", new FFSettings(0, 0, 0, 0, FFController.ControlMode.LINEAR_VELOCITY));


    public SetRightDown(Supplier<Double> setPoint) {
        super("right down", Climber.getLeftArm(), SetpointType.VELOCITY, setPoint, pidRight, ffRight, () -> new SetpointSettings(0, 0));
        namespace.publishDouble("right velocity", () -> Climber.getRightArm().getVelocity());
    }

    @Override
    public void execute() {
        namespace.update();
    }

    @Override
    public boolean isFinished() {
        return Climber.getSwitchLimit(Climber.switchLimits.RIGHT_BOTTOM);
    }
}