package org.firstinspires.ftc.teamcode.mechanisms;


import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Pinpointdrivers.GoBildaPinpointDriver;

public class mecanumDrive {
    private DcMotor frontLeftDrive, backLeftDrive,frontRightDrive, backRightDrive;

    private IMU imu ;

    private GoBildaPinpointDriver odo ; // declare odometry computer

    public void init (HardwareMap hwmap ) {

        odo = hwmap.get(GoBildaPinpointDriver.class ,"odo");

        frontLeftDrive = hwmap.get(DcMotor.class,"TopLeftWheel");
        backLeftDrive = hwmap.get(DcMotor.class,"BottomLeftWheel");
        frontRightDrive = hwmap.get(DcMotor.class,"TopRightWheel");
        backRightDrive = hwmap.get(DcMotor.class,"BottomRightWheel");





        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);

        //Odometry Computer Configuration
        odo.setOffsets(60.49,-88.296);

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hwmap.get(IMU.class, "imu");

        RevHubOrientationOnRobot revHubOrientation = new RevHubOrientationOnRobot( RevHubOrientationOnRobot.LogoFacingDirection.RIGHT, RevHubOrientationOnRobot.UsbFacingDirection.UP);

        imu.initialize(new IMU.Parameters(revHubOrientation));
    }

    public void drive (double forward, double strafe, double rotate){

        double frontLeftPower = forward +strafe +rotate;

        double backLeftPower = forward -strafe + rotate ;

        double frontRightPower = forward -strafe - rotate ;

        double backRightPower = forward +strafe -rotate;


        double maxPower = 1.0;
        double maxSpeed = 1.0 ;

        maxPower = Math.max(maxPower,Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower,Math.abs(frontRightPower));
        maxPower = Math.max(maxPower,Math.abs(backLeftPower));
        maxPower = Math.max(maxPower,Math.abs(backRightPower));

        frontLeftDrive.setPower(maxSpeed *( frontLeftPower / maxPower));
        frontRightDrive.setPower(maxSpeed *( frontRightPower / maxPower));
        backLeftDrive.setPower(maxSpeed *( backLeftPower / maxPower));
        backRightDrive.setPower(maxSpeed *( backRightPower / maxPower));
    }

    public void driveFieldRelative ( double forward, double strafe, double rotate){

        double theta = Math.atan2(forward,strafe);

        double r = Math.hypot(strafe, forward);

        theta = AngleUnit.normalizeRadians(theta- imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        double newForward = r * Math.sin(theta);
         double newStrafe = r * Math.cos(theta);


         this.drive( newForward, newStrafe, rotate);

    }
    public void resetHeading(){
        imu.resetYaw();
    }
}
