package org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.PollenShooter;

public class PollenShooter {

    private final DcMotorEx pollenShooter;// This is the motor that is being declared, in this instance it is being called a DCMotorEx

    private final PIDFController PollenShooterPIDF = new PIDFController(0.0085,0,0,0);  // this is the PID specifically for the Pollen shooter. Those values are not real and need to be dubbed in for real values.

    public enum pollenShooterStates{     // all of the Enums are used as states for the motor to in.
        // shorter shot
        WALLSHOT, // a shot from the wall
        WALLSHOTREVERSE,
        IDLE          // an idle state for when the robot is not moving
    }

    private pollenShooterStates currentState = pollenShooterStates.IDLE;   // this declares the motor to default to IDLE

    private double pollenShooterTargetVelocity = 0;    // this declares what "IDLE" is as it reads the code

    public PollenShooter(HardwareMap hmap){    // hardware map

        pollenShooter = hmap.get(DcMotorEx.class,"pollenShooter");    // Name

        pollenShooter.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);      // Must use the encoder to keep track of the robots velocity

        PollenShooterPIDF.setTolerance(50); // this is the tolerance in RPM
    }


    public void setState(PollenShooter.pollenShooterStates newState){          // this function is used to declare the different specified shot velocities needed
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

    public PollenShooter.pollenShooterStates getCurrentState() {      // function that returns the current state
        return currentState;
    }

    public double getPollenVelocity() {
        return pollenShooter.getVelocity();
    }

    public double getPollenTargetVelocity() {
        return pollenShooterTargetVelocity;
    }

    public void Pollenperiodic() {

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


}
