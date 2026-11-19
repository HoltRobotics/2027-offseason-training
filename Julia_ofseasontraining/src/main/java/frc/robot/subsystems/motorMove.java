// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class motorMove extends SubsystemBase {
  /** Creates a new motorMove. */
  private final TalonFX motor1= new TalonFX(20);

  private final DutyCycleOut motor1DC = new DutyCycleOut(0);
  public motorMove() {
    TalonFXConfiguration config1 = new TalonFXConfiguration();

    config1.Voltage.PeakForwardVoltage = 16;
     config1.Voltage.PeakForwardVoltage = -16;

     config1.CurrentLimits.StatorCurrentLimitEnable = true;
     config1.CurrentLimits.StatorCurrentLimit = 15;
     config1.CurrentLimits.SupplyCurrentLimitEnable = true;
     config1.CurrentLimits.SupplyCurrentLimit = 15;

     motor1.getConfigurator().apply(config1);

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void motorForward() {
    motor1.setControl(motor1DC.withOutput(1));
  }


  public void motorStop() {
    motor1.setControl(motor1DC.withOutput(0));
  }
  
}
