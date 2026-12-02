// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */

  /** Creates a new SiloTopR. */
 public class SiloTopR extends SequentialCommandGroup {
  /** 
   * Creates a new Autonomous Drive based on distance. This will drive out for a specified distance,
   * turn around and drive back
   * Red Top Auto
   * @param drivetrain
  */

  public SiloTopR(Drivetrain drivetrain) {
    addCommands(
      new DriveDistance(1, 2, drivetrain),
      new TurnDegrees(-1, 90, drivetrain),
      new DriveDistance(1, 2, drivetrain),
      new TurnDegrees(-1, 180, drivetrain),
      new DriveDistance(1, 38.18, drivetrain),
      new TurnDegrees(-1, 90, drivetrain),
      new DriveDistance(1, 18.5, drivetrain));
      }
}
    // Use addRequirements() here to declare subsystem dependencies.
  

