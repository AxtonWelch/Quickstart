package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.CRServo;

public class IntakeSubsystem {

    private DcMotor intake;
    private DcMotor shooterintake;

    private CRServo BigServo;
    private CRServo SmallServo;

    public IntakeSubsystem(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotor.class, "intake");
        shooterintake = hardwareMap.get(DcMotor.class, "shooterintake");
        SmallServo = hardwareMap.get(CRServo.class, "SmallServo");
        BigServo = hardwareMap.get(CRServo.class, "BigServo");
    }

    public void In() {
        intake.setPower(-1);
        shooterintake.setPower(-0.85);
        SmallServo.setPower(-1);
        BigServo.setPower(-1);
    }

    public void Out() {
        intake.setPower(1);
        shooterintake.setPower(0.85);
        SmallServo.setPower(1);
        BigServo.setPower(1);
    }

    public void Shoot() {
        intake.setPower(-1);
        shooterintake.setPower(-0.85);
        SmallServo.setPower(1);
        BigServo.setPower(1);
    }

    public void stop() {
        intake.setPower(0);
        shooterintake.setPower(0);
        SmallServo.setPower(0);
        BigServo.setPower(0);
    }



}