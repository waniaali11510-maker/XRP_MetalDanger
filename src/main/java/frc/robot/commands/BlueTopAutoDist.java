// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class BlueTopAutoDist extends SequentialCommandGroup {
  /** Creates a new BlueTopAutoDist. 
     * @param speed 
        * @param inches */
         public BlueTopAutoDist(Drivetrain drivetrain, int speed, double inches) {
           addCommands(
           new DriveDistance(1, 3.5, drivetrain),
    new TurnDegrees(-1, 90, drivetrain),
    new DriveDistance(1,34, drivetrain),
    new TurnDegrees(1, 90, drivetrain),
    new DriveDistance (1, 13.5, drivetrain));
    // Use addRequirements() here to declare subsystem dependencies.
  }

  }