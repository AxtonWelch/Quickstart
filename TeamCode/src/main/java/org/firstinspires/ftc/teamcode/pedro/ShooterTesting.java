package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

public class ShooterTesting extends SubsystemBase {

    private final DcMotorEx smallshooter;
    private final DcMotorEx bigshooter;

    public enum ShooterState {
        IDLE,
        SHORTSHOT,
        LONGSHOT,
        REVERSESHORTSHOT,
        REVERSELONGSHOT
    }


    private ShooterState currentState = ShooterState.IDLE;
    private ShooterState BIGCurrentState = ShooterState.IDLE;

    //smallshooter PIDF values
    private final PIDFController pidf =
            new PIDFController(0.001, 0.0000, 0.1, 0.001);

    //bigshooter PIDF values
    private final PIDFController BIGpidf =
            new PIDFController(0.8, 0.0000, 0.2, 0.1);

    private double smalltargetVelocity = 0;
    private double BIGtargetVelocity = 0;

    public ShooterTesting(HardwareMap hMap) {
    }
        bigshooter = hMap.get(DcMotorEx.class,"bigshooter");
        pollenshooter = hMap.get(DcMotorEx.class, "bigshooter");
        bigshooter.setDirection(DcMotorSimple.Direction.REVERSE);

        smallshooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        bigshooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        pidf.setTolerance(50); // velocity tolerance
        BIGpidf.setTolerance(50); // velocity tolerance

    }

    public void setState(ShooterState newState) {
        if (newState != currentState) {
            pidf.reset();
        }

        currentState = newState;

        switch (newState) {
            case IDLE:
                smalltargetVelocity = 0;
                break;

            case SHORTSHOT:
                smalltargetVelocity = 1000;
                break;

            case LONGSHOT:
                smalltargetVelocity = 1850;
                break;

            case REVERSESHORTSHOT:
                smalltargetVelocity = -1000;
                break;

            case REVERSELONGSHOT:
                smalltargetVelocity = -1850;
                break;
        }

        pidf.setSetPoint(smalltargetVelocity);
    }

    /*public void setReverseState(ShooterREVERSEState newREVERSEState) {
        if (newREVERSEState != currentReverseState) {
            pidf.reset();
        }

        currentReverseState = newREVERSEState;

        switch (newREVERSEState) {
            case REVERSEIDLE:
                smalltargetVelocity = 0;
                break;

            case REVERSESHORTSHOT:
                smalltargetVelocity = -900;
                break;

            case REVERSELONGSHOT:
                smalltargetVelocity = -1550;
                break;
        }

        pidf.setSetPoint(smalltargetVelocity);
    }


    public void setBIGState(ShooterState BignewState) {
        if (BignewState != BIGCurrentState) {
            BIGpidf.reset();
        }

        BIGCurrentState = BignewState;

        switch (BignewState) {
            case IDLE:
                BIGtargetVelocity = 0;
                break;

            case SHORTSHOT:
                BIGtargetVelocity = 6000;
                break;

            case LONGSHOT:
                BIGtargetVelocity = 1875;
                break;
        }

        BIGpidf.setSetPoint(BIGtargetVelocity);
    }*/

    public void setReverseBIGState(ShooterState BignewState) {
        if (BignewState != BIGCurrentState) {
            BIGpidf.reset();
        }

        BIGCurrentState = BignewState;

        switch (BignewState) {
            case IDLE:
                BIGtargetVelocity = 0;
                break;

            case SHORTSHOT:
                BIGtargetVelocity = -6000;
                break;

            case LONGSHOT:
                BIGtargetVelocity = -1875;
                break;
        }

        BIGpidf.setSetPoint(BIGtargetVelocity);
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
        //double BIGvelocity = bigshooter.getVelocity();
        double power = pidf.calculate(velocity);
        //double BIGpower = BIGpidf.calculate(BIGvelocity);

        power = Math.max(-1.0, Math.min(1.0, power));
        //BIGpower = Math.max(-1.0, Math.min(1.0, BIGpower));

        switch (currentState) {
            case IDLE:
                smallshooter.setPower(0);
                //bigshooter.setPower(0);
                break;

            case SHORTSHOT:
                smallshooter.setPower(-power);
                //bigshooter.setPower(-BIGpower);
                break;

            case LONGSHOT:
                smallshooter.setPower(-power);
                //bigshooter.setPower(-BIGpower);
                break;
        }
    }
