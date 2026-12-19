package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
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

    public Command In() {
        return instant(() -> {
            intake.setPower(-1);
            shooterintake.setPower(-0.85);
            SmallServo.setPower(-1);
            BigServo.setPower(-1);
        });
    }

    public Command Out() {
        return instant(() -> {
            intake.setPower(1);
            shooterintake.setPower(0.85);
            SmallServo.setPower(1);
            BigServo.setPower(1);
        });
    }

    public Command Shoot() {
        return instant(() -> {
            intake.setPower(-1);
            shooterintake.setPower(-0.85);
            SmallServo.setPower(1);
            BigServo.setPower(1);
        });
    }

    public Command stop() {
        return instant(() -> {
            intake.setPower(0);
            shooterintake.setPower(0);
            SmallServo.setPower(0);
            BigServo.setPower(0);
        });
    }



}