// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.commands.SetClimberDown;
import frc.robot.commands.SetClimberUp;
import frc.robot.subsystems.Climber;
import spikeslib.dashboard.RootNamespace;

public class Robot extends TimedRobot {

    private final RootNamespace namespace = new RootNamespace("robot");

    public Robot() {
        namespace.publishCommand("climber up", new SetClimberUp(Climber.getInstance()));
        namespace.publishCommand("climber down", new SetClimberDown(Climber.getInstance()));
    }

    @Override
    public void robotPeriodic() {
        namespace.update();
        CommandScheduler.getInstance().run();
    }

    @Override
    public void disabledInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void disabledPeriodic() {

    }

    @Override
    public void autonomousInit() {

    }

    @Override
    public void autonomousPeriodic() {

    }

    @Override
    public void teleopInit() {

    }

    @Override
    public void teleopPeriodic() {

    }

    @Override
    public void testInit() {
        CommandScheduler.getInstance().cancelAll();
    }

    @Override
    public void testPeriodic() {

    }

    @Override
    public void simulationInit() {

    }

    @Override
    public void simulationPeriodic() {

    }
}