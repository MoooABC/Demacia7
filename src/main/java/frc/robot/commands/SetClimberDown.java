package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import spikeslib.control.*;
import spikeslib.dashboard.RootNamespace;

import java.util.function.Supplier;

public class SetClimberDown extends SequentialCommandGroup {

    private final static RootNamespace namespace = new RootNamespace("down");
    private final static Supplier<Double> setPoint = namespace.addTunableDouble("setpoint 555", 0.0);

    public SetClimberDown() {
        super(new SetRightDown(setPoint).alongWith(new SetLeftDown(setPoint)));
    }

}