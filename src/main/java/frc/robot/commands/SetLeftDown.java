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

public class SetLeftDown extends MoveMotoredSubsystemWithPID {

    private static final RootNamespace namespace = new RootNamespace("left down");

    private static final Supplier<PIDSettings> pidLeft = namespace.addPIDNamespace("left pid", new PIDSettings(0, 0, 0, 0));
    private static final Supplier<FFSettings> ffLeft = namespace.addFFNamespace("left feed forward", new FFSettings(0, 0, 0, 0, FFController.ControlMode.LINEAR_VELOCITY));


    public SetLeftDown(Supplier<Double> setPoint) {
        super("Left down", Climber.getRightArm(), SetpointType.VELOCITY, setPoint, pidLeft, ffLeft, () -> new SetpointSettings(0, 0));
        namespace.publishDouble("left velocity", () -> Climber.getLeftArm().getVelocity());
    }

    @Override
    public void execute() {
        namespace.update();
    }

    @Override
    public boolean isFinished() {
        return Climber.getSwitchLimit(Climber.switchLimits.LEFT_BOTTOM);
    }
}