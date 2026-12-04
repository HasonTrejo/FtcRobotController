package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class hood {
    private Servo servo;
    public void init(HardwareMap hwmap) {
        servo = hwmap.get(Servo.class, "hood");
        servo.setDirection(Servo.Direction.REVERSE);
    }

    public void setPosition(double position) {
        servo.setPosition(position);
    }
    public double getPosition(){
        return servo.getPosition();
    }
}
