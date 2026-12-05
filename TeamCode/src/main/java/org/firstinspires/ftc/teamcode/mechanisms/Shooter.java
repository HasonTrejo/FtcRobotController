package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private DcMotorEx flyWheel1;
    private DcMotorEx flyWheel2;

    private double targetVelocity = 0.0;

    public void init (HardwareMap hwmap ) {

        //  Callinng wheel names
        flyWheel1 = hwmap.get(DcMotorEx.class,"flyWheel1");
        flyWheel2 = hwmap.get(DcMotorEx.class,"flyWheel2");

        // Setting Dirrections
        flyWheel1.setDirection(DcMotor.Direction.REVERSE);
        flyWheel2.setDirection(DcMotor.Direction.FORWARD);

       //setting motor behavior
        flyWheel1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flyWheel2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        flyWheel1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flyWheel2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }
    public void shooterConfig() {
        double F = 32767.0/2800;
        double P = F * 0.1;
        double I = P * 0.3;
        double D = 0.00;

        //Setting PIDF Coefficients
        flyWheel1.setVelocityPIDFCoefficients(P,I,D,F);
        flyWheel2.setVelocityPIDFCoefficients(P,I,D,F);
    }
    public void setSpeed(double speed) {

        targetVelocity = speed;
        flyWheel1.setVelocity(speed);
        flyWheel2.setVelocity(speed);
    }
    public double getSpeed1() {
        return flyWheel1.getVelocity();
    }

    public double getSpeed2() {
        return flyWheel2.getVelocity() ;
    }

    public double getAverageSpeed() {
        return (flyWheel1.getVelocity() + flyWheel2.getVelocity())/2.0 ;
    }

    public boolean isAtSpeed(double tolerance){
        if (targetVelocity == 0.0){
            return false;
        }
        boolean fw1Ready = Math.abs(getSpeed1() - targetVelocity) <= tolerance;
        boolean fw2Ready = Math.abs(getSpeed2() - targetVelocity) <= tolerance;
        return fw1Ready && fw2Ready;
    }

    public void stop() {
        targetVelocity = 0.0;
        flyWheel1.setPower(0.0);
        flyWheel2.setPower(0.0);
    }

}
