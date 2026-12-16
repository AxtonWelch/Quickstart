package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;



public class ShooterTesting extends SubsystemBase{

    private final DcMotorEx pollenShooter;// This is the motor that is being declared, in this instance it is being called a DCMotorEx
    private final DcMotorEx NectarShooter;
    private final PIDFController PollenShooterPIDF = new PIDFController(0.0085,0,0,0);  // this is the PID specifically for the Pollen shooter. Those values are not real and need to be dubbed in for real values.
    private final PIDFController NectarshooterPIDF = new PIDFController(0.0085,0,0,0);  // this is the PID specifically for the Pollen shooter. Those values are not real and need to be dubbed in for real values.


    public enum pollenShooterStates{     // all of the Enums are used as states for the motor to in.
        // shorter shot
        WALLSHOT, // a shot from the wall
        WALLSHOTREVERSE,
        IDLE          // an idle state for when the robot is not moving
    }

    public enum NectarShooterStates{
        //ShortShot,
        WallShot,
        //ShortShotReverse,
        WallShotReverse,
        Idle
    }

    private pollenShooterStates currentState = pollenShooterStates.IDLE;   // this declares the motor to default to IDLE

    private NectarShooterStates currentNectarState = NectarShooterStates.Idle;
    private double pollenShooterTargetVelocity = 0;    // this declares what "IDLE" is as it reads the code

    private double NectarShooterTargetVelocity = 0;

    public ShooterTesting(HardwareMap hmap){    // hardware map

        pollenShooter = hmap.get(DcMotorEx.class,"pollenShooter");    // Name
        NectarShooter = hmap.get(DcMotorEx.class, "NectarShooter");

        pollenShooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);      // Must use the encoder to keep track of the robots velocity
        NectarShooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        PollenShooterPIDF.setTolerance(50); // this is the tolerance in RPM
        NectarshooterPIDF.setTolerance(50);
    }

    public void setState(pollenShooterStates newState){          // this function is used to declare the different specified shot velocities needed
        if (newState != currentState){
            PollenShooterPIDF.reset();
        }

        currentState = newState;

        switch (newState) {
            case IDLE:
                pollenShooterTargetVelocity = 0;        // all of these values are meaningless and have never been tested. Ensure that these are replaced with numbers that mean something
                break;

            /*case SHORTSHOT:
                pollenShooterTargetVelocity = 1;
                break;

             */

            case WALLSHOT:
                pollenShooterTargetVelocity = 1720;
                break;

            /*case SHORTSHOTREVERSE:
                pollenShooterTargetVelocity = -1;
                break;

             */

            case WALLSHOTREVERSE:
                pollenShooterTargetVelocity = -1720;
                break;

        }

        PollenShooterPIDF.setSetPoint(pollenShooterTargetVelocity);
    }

    public void setNectarState(NectarShooterStates newNectarState){          // this function is used to declare the different specified shot velocities needed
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



    public pollenShooterStates getCurrentState() {      // function that returns the current state
        return currentState;
    }

    public double getPollenVelocity() {
        return pollenShooter.getVelocity();
    }

    public double getNectarVelocity() {
        return NectarShooter.getVelocity();
    }

    public double getPollenTargetVelocity() {
        return pollenShooterTargetVelocity;
    }

    public double getNectarTargetVelocity() {
        return NectarShooterTargetVelocity;
    }

    public NectarShooterStates getCurrentNectarState() {
        return currentNectarState;
    }
    public void Pollenperiodic(){

        double velocity = pollenShooter.getVelocity();     // simplifying the variable for velocity
        double power = PollenShooterPIDF.calculate(velocity);    // using the PIDF to calculate the proper "power"

        power = Math.max(-1.0, Math.min(1, power));           // Clamping the power so it won't exceed the bounds of 0 or 1

        switch (currentState) {
            case IDLE:
                pollenShooter.setPower(power);
                break;

            /*case SHORTSHOT:
                pollenShooter.setPower(power);
                break;

             */

            case WALLSHOT:
                pollenShooter.setPower(power);
                break;

            case WALLSHOTREVERSE:
                pollenShooter.setPower(power);
                break;
        }

    }
    public void Nectarperiodic(){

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

    }
}