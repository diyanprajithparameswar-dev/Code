// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.subsystems.hood;


public class RobotContainer {

  private final hood hoodSubsystem = new hood();
  private final XboxController driverController = new XboxController(0);

  public RobotContainer() {
    configureButtonBindings();
  }

  private void configureButtonBindings() {

    // A button → move hood to 10 degrees and so on for other buttons
    new JoystickButton(driverController, 1)
    .onTrue(new InstantCommand(
        () -> hoodSubsystem.setTargetAngle(10),
        hoodSubsystem
    ));

    new JoystickButton(driverController, 2)
    .onTrue(new InstantCommand(
        () -> hoodSubsystem.setTargetAngle(20),
        hoodSubsystem
    ));
    new JoystickButton(driverController, 3)
    .onTrue(new InstantCommand(
        () -> hoodSubsystem.setTargetAngle(30),
        hoodSubsystem
    ));
    new JoystickButton(driverController, 4)
    .onTrue(new InstantCommand(
        () -> hoodSubsystem.setTargetAngle(40),
        hoodSubsystem
    ));
  }
}