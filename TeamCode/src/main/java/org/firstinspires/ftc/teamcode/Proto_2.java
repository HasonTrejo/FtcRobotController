package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.Shooter;
import org.firstinspires.ftc.teamcode.mechanisms.blocker;
import org.firstinspires.ftc.teamcode.mechanisms.hood;
import org.firstinspires.ftc.teamcode.mechanisms.mecanumDrive;


@TeleOp(name = "Proto2", group = "Robot")

public class Proto_2 extends OpMode {

    mecanumDrive drive = new mecanumDrive() ;

    Shooter shooter = new Shooter();

    hood hoodServo = new hood();

    blocker blockerServo = new blocker();

    private DcMotor intake;

    private final double Target_Velocity = 1000.0;
    private final double SPEED_Tolerance = 50.0;
    double forward, strafe, rotate ;

    boolean shooterOn = false;
    boolean lastA = false;

    private boolean wasShooterReady = false;


    private boolean lastRightBumper = false;
    private boolean lastLeftBumper = false;

    private boolean blockerOpen = false;
    private boolean lastDpadUp = false;
    private double intakePower = 0.0; // Tracks current state: 1.0 (in), -1.0 (out), or 0.0 (off)

    private final double BLOCKER_CLOSED_POS = 0.1;
    private final double BLOCKER_OPEN_POS = 0.0;


    @Override
    public void init() {
        drive.init(hardwareMap, telemetry);
        shooter.init(hardwareMap);
        shooter.shooterConfig();
        hoodServo.init(hardwareMap);
        blockerServo.init(hardwareMap);

        intake = hardwareMap.get(DcMotor.class,"intake");
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

    }

    @Override
    public void loop() {

        //intake code
        // Toggle forward intake with Right Bumper
        if (gamepad1.right_bumper && !lastRightBumper) {
            intakePower = (intakePower == 1.0) ? 0.0 : 1.0;
        }
        lastRightBumper = gamepad1.right_bumper;

        // Toggle reverse intake with Left Bumper
        if (gamepad1.left_bumper && !lastLeftBumper) {
            intakePower = (intakePower == -1.0) ? 0.0 : -1.0;
        }
        lastLeftBumper = gamepad1.left_bumper;

         // Apply the chosen power once per loop
        intake.setPower(intakePower);



        // intake.setPower(gamepad1.right_trigger- gamepad1.left_trigger);

        //Drive Calling Code
        drive.driveFieldRelative(gamepad1);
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
        shooter.setSpeed(shooterOn ? Target_Velocity : 0);

        if (gamepad1.y){
            hoodServo.setPosition(0.275);
        } else if (gamepad1.x){
            hoodServo.setPosition(0.075);
        } else if(gamepad1.b){
            hoodServo.setPosition(0.025);
        }

        if(gamepad1.dpad_left){
            drive.resetHeading();
        }

        boolean shooterReady = shooterOn && Math.abs(shooter.getSpeed1() - Target_Velocity) <= SPEED_Tolerance;
        if (shooterReady && !wasShooterReady) {
            gamepad1.rumble(250); // Buzzes once for 250 milliseconds when target speed is reached
        }
        wasShooterReady = shooterReady;

        if (gamepad1.dpad_up ) {
            blockerServo.setPosition(BLOCKER_OPEN_POS);
        } else if (gamepad1.dpad_down) {
            blockerServo.setPosition(BLOCKER_CLOSED_POS);

        }


        telemetry.addData("Shooter on", shooterOn);
        telemetry.addData("ShooterVelocity", shooter.getSpeed1());
        telemetry.addData("Hood Position", hoodServo.getPosition());
        telemetry.addData("Shooter Ready", shooterReady? "Yes-Fire": "SpinningUp...");
        telemetry.addData("BlockerPos",blockerServo.getPosition());
        drive.odo.update();
        telemetry.update();


    }
}
