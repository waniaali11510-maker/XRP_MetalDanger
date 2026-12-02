// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.Drivetrain;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;



public class RedBottomAutoDist extends SequentialCommandGroup {
  /** Creates a new RedBottomAutoDist. 
   * @param drivetrain
   * */
                 public RedBottomAutoDist(Drivetrain drivetrain, int speed, double inches, int degrees) {
                   addCommands(
                     new DriveDistance(1, 24.5, drivetrain),
              new TurnDegrees(1, 90, drivetrain),
      new DriveDistance(1, 27.6, drivetrain));
   
  }

  }
