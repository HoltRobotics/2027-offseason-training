// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import frc.robot.Constants.elevatorConstants;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class motor extends SubsystemBase {

private final TalonFX motor1 = new TalonFX(elevatorConstants.motor1ID);

//private final DutyCycleOut motor1DC = new DutyCycleOut(0);

private final VelocityVoltage motor1VV = new VelocityVoltage(0);

private final PositionVoltage motor1PV = new PositionVoltage(0);

  /** Creates a new motor. */
  public motor() {
    TalonFXConfiguration config1 = new TalonFXConfiguration();

    config1.Voltage.PeakForwardVoltage = 16;
    config1.Voltage.PeakReverseVoltage = -16;

    config1.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

    config1.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config1.Slot0.kP = 0.45; // An error of 0.5 rotations results in 1.2 volts output
    config1.Slot0.kS = 0.25; // Add 0.05 V output to overcome static friction
    config1.Slot0.kV = 0.12; // A velocity target of 1 rps results in 0.12 V output
    config1.Slot0.kG = 0.35;
    config1.Slot0.kI = 0; // no output for integrated error
    config1.Slot0.kD = 0.; // no output for error derivative

    config1.CurrentLimits.StatorCurrentLimitEnable = false;
    config1.CurrentLimits.StatorCurrentLimit = elevatorConstants.statorLimit;
    config1.CurrentLimits.SupplyCurrentLimitEnable = false;
    config1.CurrentLimits.SupplyCurrentLimit = elevatorConstants.currentlimit;

    config1.SoftwareLimitSwitch.ForwardSoftLimitEnable = true;
    config1.SoftwareLimitSwitch.ReverseSoftLimitEnable = false;

    config1.SoftwareLimitSwitch.ForwardSoftLimitThreshold = elevatorConstants.forwardLimit;
    config1.SoftwareLimitSwitch.ReverseSoftLimitThreshold = elevatorConstants.reverseLimit;

    motor1.getConfigurator().apply(config1);

  }

  @Override
  public void periodic() {
    double mRot = motor1.getPosition().getValueAsDouble();
   System.out.println(mRot);
    // This method will be called once per scheduler run
  }

  public void motorForward() {
    motor1.setControl(motor1VV.withVelocity(elevatorConstants.moveElevatorUp));
  }

  public void motorReverse() {
    motor1.setControl(motor1VV.withVelocity(elevatorConstants.moveElveatorDown));
  }

  public void motorStop() {
    motor1.setControl(motor1VV.withVelocity(elevatorConstants.elevatorIdle));
  }

  public void elevatorUpFull() {
    motor1.setControl(motor1PV.withPosition(elevatorConstants.elevatorUp));
  }

  public void elevatorUpHalf() {
    motor1.setControl(motor1PV.withPosition(elevatorConstants.elevatorHalf));
  }

  public void elevatorDown() {
    motor1.setControl(motor1PV.withPosition(elevatorConstants.elevatorDown));
  }

}
