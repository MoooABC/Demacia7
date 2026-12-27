package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Climber;

public class SetClimberUp extends Command {

    private final Climber climber;
    private final double speed = 0.5;

    public SetClimberUp(Climber climber) {
        this.climber = climber;
    }

    @Override
    public void execute() {
        climber.set(isRightFinished() ? 0.0 : speed, isLeftFinished() ? 0.0 : speed);
    }


    private boolean isLeftFinished() {
        return climber.getSwitchLimit(Climber.switchLimits.LEFT_TOP);
    }

    private boolean isRightFinished() {
        return climber.getSwitchLimit(Climber.switchLimits.RIGHT_TOP);
    }

    @Override
    public boolean isFinished() {
        return isLeftFinished() && isRightFinished();
    }

    @Override
    public void end(boolean interrupted) {
        climber.stop();
    }
}
