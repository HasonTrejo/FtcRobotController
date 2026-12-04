package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private DcMotorEx flyWheel;

    public void init (HardwareMap hwmap ) {
        flyWheel = hwmap.get(DcMotorEx.class,"flyWheel");
        flyWheel.setDirection(DcMotor.Direction.FORWARD);
        flyWheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flyWheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
    }
    public void shooterConfig() {
        double F = 32767.0/2800;
        double P = F * 0.1;
        double I = P * 0.3;
        double D = 0.00;

        flyWheel.setVelocityPIDFCoefficients(P,I,D,F);
    }
    public void setSpeed(double speed) {
        flyWheel.setVelocity(speed);
    }
    public double getSpeed() {
        return flyWheel.getVelocity();
    }

}
