package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class blocker {
    private Servo blocker;
    public void init(HardwareMap hwmap) {
        blocker = hwmap.get(Servo.class, "blocker");
        blocker.setDirection(Servo.Direction.REVERSE);
    }

    public void setPosition(double position) {
        blocker.setPosition(position);
    }
    public double getPosition(){
        return blocker.getPosition();
    }
}
