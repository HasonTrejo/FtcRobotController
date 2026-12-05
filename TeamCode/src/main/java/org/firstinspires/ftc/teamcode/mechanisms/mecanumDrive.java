package org.firstinspires.ftc.teamcode.mechanisms;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.Pinpointdrivers.GoBildaPinpointDriver;

public class mecanumDrive {
    private DcMotor frontLeftDrive, backLeftDrive,frontRightDrive, backRightDrive;


    public GoBildaPinpointDriver odo ; // declare odometry computer

    public void init (HardwareMap hwmap, Telemetry telemetry) {

        odo = hwmap.get(GoBildaPinpointDriver.class ,"odo");

        frontLeftDrive = hwmap.get(DcMotor.class,"TopLeftWheel");
        backLeftDrive = hwmap.get(DcMotor.class,"BottomLeftWheel");
        frontRightDrive = hwmap.get(DcMotor.class,"TopRightWheel");
        backRightDrive = hwmap.get(DcMotor.class,"BottomRightWheel");





        frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
        backLeftDrive.setDirection(DcMotor.Direction.REVERSE);

        //Odometry Computer Configuration
        odo.setOffsets(60.49,-88.296);
        odo.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        odo.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED, GoBildaPinpointDriver.EncoderDirection.FORWARD);

        //Odometry Starting Position( For now only Reset IMU)
        odo.resetPosAndIMU();

        telemetry.addData("Status", "Initialized");

        frontLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        //imu = hwmap.get(IMU.class, "imu");

       // RevHubOrientationOnRobot revHubOrientation = new RevHubOrientationOnRobot( RevHubOrientationOnRobot.LogoFacingDirection.RIGHT, RevHubOrientationOnRobot.UsbFacingDirection.UP);

       // imu.initialize(new IMU.Parameters(revHubOrientation));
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

    public void driveFieldRelative (Gamepad gamepad1){

        double forward, strafe,rotate, heading,cosAngle,sinAngle,globalStrafe, globalForward, maxPower;

        maxPower =1.0 ;


        //setting gamestick controlls
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        // Making Math Easier
        Pose2D pos = odo.getPosition();
        heading = pos.getHeading(AngleUnit.RADIANS);

        cosAngle = Math.cos(Math.PI /2 - heading) ;
        sinAngle = Math.sin(Math.PI/2 - heading);

        //Implementing Rotational Matrix
        globalStrafe = -forward *sinAngle +strafe*cosAngle;
        globalForward = forward *cosAngle+strafe*sinAngle;

        double [] newWheelSpeeds = new double[4];

        newWheelSpeeds[0] = globalForward + globalStrafe + rotate;
        newWheelSpeeds[1] = globalForward - globalStrafe - rotate;
        newWheelSpeeds[2] = globalForward - globalStrafe + rotate;
        newWheelSpeeds[3] = globalForward + globalStrafe - rotate;

        for( double speed : newWheelSpeeds) {
            maxPower = Math.max(maxPower, Math.abs(speed));
        }

        //setting new wheel values
        frontLeftDrive.setPower(newWheelSpeeds[0]/maxPower);
        frontRightDrive.setPower(newWheelSpeeds[1]/maxPower);
        backLeftDrive.setPower(newWheelSpeeds[2]/maxPower);
        backRightDrive.setPower(newWheelSpeeds[3]/maxPower);


      //  telemetry.addData("Robot Xpos", pos.getX(DistanceUnit.MM));
       // telemetry.addData("Robot Ypos", pos.getY((DistanceUnit.MM)));
       // telemetry.addData("Robot HEading", heading);
       // telemetry.addData("Forward Speed", globalForward);
       // telemetry.addData("strafe Speed", globalStrafe);


        //



    }
    public void resetHeading(){
        Pose2D currentPos = odo.getPosition();
        odo.setPosition(new Pose2D(
                DistanceUnit.MM,
                currentPos.getX(DistanceUnit.MM),
                currentPos.getY(DistanceUnit.MM),
                AngleUnit.RADIANS,
                0.0
        ));
    }
    }

