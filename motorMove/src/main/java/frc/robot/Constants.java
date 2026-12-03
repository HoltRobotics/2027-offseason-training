// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static class elevatorConstants {
    public static final int motor1ID = 20; //TODO
    public static final double statorLimit = 15;
    public static final double currentlimit = 15;
    public static final double forwardLimit = 15.75; //TODO
    public static final double reverseLimit = 99999999;
    public static final double moveElevatorUp = 10;
    public static final double moveElveatorDown = -10;
    public static final double elevatorIdle = 0;
    public static final double elevatorUp = 15.75; //TODO
    public static final double elevatorHalf = 7.5; //TODO
    public static final double elevatorDown = 0;
  }

}
