package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class SetClimberUp extends Command {

    private final Climber climber;

    public SetClimberUp(Climber climber) {
        this.climber = climber;
    }

    @Override
    public void execute() {
        climber.set(1.0, 1.0);
    }

    @Override
    public boolean isFinished() {
        return climber.getSwitchLimit(Climber.switchLimits.LEFT_TOP) && climber.getSwitchLimit(Climber.switchLimits.RIGHT_TOP);
    }

    @Override
    public void end(boolean interrupted) {
        climber.stop();
    }
}
