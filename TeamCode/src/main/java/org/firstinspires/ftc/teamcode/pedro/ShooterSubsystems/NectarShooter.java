package org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.NectarShooter;

public class NectarShooter {

    private final DcMotorEx NectarShooter;


    private final PIDFController NectarshooterPIDF = new PIDFController(0.095,0,0,0);  // this is the PID specifically for the Pollen shooter. Those values are not real and need to be dubbed in for real values.


    public enum NectarShooterStates{
        //ShortShot,
        WallShot,
        //ShortShotReverse,
        WallShotReverse,
        Idle
    }

    private NectarShooterStates currentNectarState = NectarShooterStates.Idle;


    private double NectarShooterTargetVelocity = 0;


    public NectarShooter(HardwareMap hmap){    // hardware map

        NectarShooter = hmap.get(DcMotorEx.class, "NectarShooter");

        NectarShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        NectarshooterPIDF.setTolerance(50);
    }

    public void setNectarState(NectarShooter.NectarShooterStates newNectarState){          // this function is used to declare the different specified shot velocities needed
        if (newNectarState != currentNectarState){
            NectarshooterPIDF.reset();
        }

        currentNectarState = newNectarState;

        switch (newNectarState) {
            case Idle:
                NectarShooterTargetVelocity = 0;        // all of these values are meaningless and have never been tested. Ensure that these are replaced with numbers that mean something
                break;

            /*case ShortShot:
                pollenShooterTargetVelocity = 1;
                break;

             */

            case WallShot:
                NectarShooterTargetVelocity = 1500;
                break;

            /*case ShortShotReverse:
                pollenShooterTargetVelocity = -1;
                break;

             */

            case WallShotReverse:
                NectarShooterTargetVelocity = -1500;
                break;

        }

        NectarshooterPIDF.setSetPoint(NectarShooterTargetVelocity);
    }

    public double getNectarVelocity() {
        return NectarShooter.getVelocity();
    }

    public double getNectarTargetVelocity() {
        return NectarShooterTargetVelocity;
    }

    public NectarShooter.NectarShooterStates getCurrentNectarState() {
        return currentNectarState;
    }

    public double Nectarperiodic(){

        double velocity = NectarShooter.getVelocity();     // simplifying the variable for velocity
        double power = NectarshooterPIDF.calculate(velocity);    // using the PIDF to calculate the proper "power"

        power = Math.max(-1.0, Math.min(1, power));           // Clamping the power so it won't exceed the bounds of 0 or 1

        switch (currentNectarState) {
            case Idle:
                NectarShooter.setPower(power);
                break;

            /*case SHORTSHOT:
                NectarShooter.setPower(power);
                break;

             */

            case WallShot:
                NectarShooter.setPower(power);
                break;

            case WallShotReverse:
                NectarShooter.setPower(power);
                break;
        }

        return velocity;
    }

}
