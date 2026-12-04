package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.mechanisms.hood;
import org.firstinspires.ftc.teamcode.mechanisms.mecanumDrive;


@TeleOp(name = "Proto2", group = "Robot")

public class Proto_2 extends OpMode {

    mecanumDrive drive = new mecanumDrive() ;

    Shooter shooter = new Shooter();

    hood hoodServo = new hood();

    private DcMotor intake;
    double forward, strafe, rotate ;

    boolean shooterOn = false;
    boolean lastA = false;

    @Override
    public void init() {
        drive.init(hardwareMap);
        shooter.init(hardwareMap);
        shooter.shooterConfig();
        hoodServo.init(hardwareMap);

        intake = hardwareMap.get(DcMotor.class,"intake");

    }

    @Override
    public void loop() {

        intake.setPower(gamepad1.right_trigger- gamepad1.left_trigger);

        //Drive Calling Code
        drive.driveFieldRelative();
        //

        /*
        forward = -gamepad1.left_stick_y;
       strafe = -gamepad1.left_stick_x;
        rotate = -gamepad1.right_stick_x;
        drive.drive(forward,strafe,rotate);
         */
        if(gamepad1.a && !lastA){
            shooterOn = !shooterOn;
        }
        lastA = gamepad1.a;
        //First number is Speed, second is StopSpeed
        shooter.setSpeed(shooterOn ? 1200 : 0);

        if (gamepad1.y){
            hoodServo.setPosition(0.275);
        }
        if (gamepad1.x){
            hoodServo.setPosition(0.075);
        }
        if(gamepad1.b){
            hoodServo.setPosition(0.025);
        }

        if(gamepad1.dpad_down){
            drive.resetHeading();
        }


        telemetry.addData("Shooter on", shooterOn);
        telemetry.addData("ShooterVelocity", shooter.getSpeed());
        telemetry.addData("Hood Position", hoodServo.getPosition());

        drive.odo.update();
        telemetry.update();


    }
}
