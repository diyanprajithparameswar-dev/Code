package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class hood extends SubsystemBase {
  private TalonFX motor1 = new TalonFX(0);
  private PIDController pid = new PIDController(0.5, 0, 0);
  public static final double gearratio = 100;
  private double targetAngle = 0;

    public void setTargetAngle(double angle) {
        targetAngle = angle;
      }
  /** Creates a new hood. */
  public hood() {
    
   
     pid.setTolerance(0.01);


  }
 
  @Override
  public void periodic() {
    
    double targetrot = (targetAngle/360)*gearratio;
    // This method will be called once per scheduler run
      double currentRotations = motor1.getPosition().getValueAsDouble();
          double output = pid.calculate(currentRotations, targetrot);
          output = Math.max(-1.0, Math.min(1.0, output));
          motor1.set(output);
  }
}
