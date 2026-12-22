package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;
import spikeslib.control.*;
import spikeslib.dashboard.RootNamespace;

import java.util.function.Supplier;

public class SetClimberDown extends Command {

    private final Climber climber;
    private final RootNamespace namespace = new RootNamespace("climber down");

    private final Supplier<PIDSettings> pidRight = namespace.addPIDNamespace("right pid", new PIDSettings(0, 0, 0, 0));
    private final Supplier<FFSettings> ffRight = namespace.addFFNamespace("right feed forward", new FFSettings(0, 0, 0, 0, FFController.ControlMode.ANGULAR_POSITION));

    private final Supplier<PIDSettings> pidLeft = namespace.addPIDNamespace("left pid", new PIDSettings(0, 0, 0, 0));
    private final Supplier<FFSettings> ffLeft = namespace.addFFNamespace("left feed forward", new FFSettings(0, 0, 0, 0, FFController.ControlMode.ANGULAR_POSITION));


    public SetClimberDown(Climber climber) {
        this.climber = climber;
    }

    @Override
    public void execute() {
        namespace.update();
        climber.setClosedLoopSettings(
                new ClosedLoopSettings(
                        pidRight.get(),
                        ffRight.get(),
                        new SetpointSettings(0, 0)
                ),
                new ClosedLoopSettings(
                        pidLeft.get(),
                        ffLeft.get(),
                        new SetpointSettings(0, 0)
                )
        );
    }

    @Override
    public boolean isFinished() {
        return climber.getSwitchLimit(Climber.switchLimits.LEFT_BOTTOM) && climber.getSwitchLimit(Climber.switchLimits.RIGHT_BOTTOM);
    }

    @Override
    public void end(boolean interrupted) {
        climber.stop();
    }
}
