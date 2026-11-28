package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

public class ShooterTesting extends SubsystemBase {

    private final DcMotorEx smallshooter;
    private final DcMotorEx bigshooter;

    public enum ShooterState {
        IDLE,
        SHORTSHOT,
        LONGSHOT
    }

    private ShooterState currentState = ShooterState.IDLE;

    private final PIDFController pidf =
            new PIDFController(1, 0.0000, 0.0000, 0);

    private double targetVelocity = 0;

    public ShooterTesting(HardwareMap hMap) {

        smallshooter = hMap.get(DcMotorEx.class,"smallshooter");
        bigshooter = hMap.get(DcMotorEx.class,"bigshooter");

        bigshooter.setDirection(DcMotorSimple.Direction.REVERSE);

        smallshooter.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        bigshooter.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        pidf.setTolerance(50); // velocity tolerance
    }

    public void setState(ShooterState newState) {
        if (newState != currentState) {
            pidf.reset();
        }

        currentState = newState;

        switch (newState) {
            case IDLE:
                targetVelocity = 0;
                break;

            case SHORTSHOT:
                targetVelocity = 1400;
                break;

            case LONGSHOT:
                targetVelocity = 1850;
                break;
        }

        pidf.setSetPoint(targetVelocity);
    }

    public ShooterState getCurrentState() {
        return currentState;
    }

    public double getShooterVelocity() {
        return smallshooter.getVelocity();
    }

    public boolean atSpeed() {
        return pidf.atSetPoint();
    }

    @Override
    public void periodic() {

        double velocity = smallshooter.getVelocity();
        double power = pidf.calculate(velocity);

        power = Math.max(-1.0, Math.min(1.0, power));

        switch (currentState) {
            case IDLE:
                smallshooter.setPower(0);
                bigshooter.setPower(0);
                break;

            case SHORTSHOT:
                smallshooter.setPower(power);
                bigshooter.setPower(power);
                break;

            case LONGSHOT:
                smallshooter.setPower(power);
                bigshooter.setPower(power);
                break;
        }
    }
}