package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;

@TeleOp(name = "Pedro TeleOp")
public class PedroTeleOp extends OpMode {

    private Follower follower;

    private IntakeSubsystem intake;

    //private ShooterSubsystem Shooter;

    private ShooterTesting ShooterPID;


    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);
        //Shooter = new ShooterSubsystem(hardwareMap);

        ShooterPID = new ShooterTesting(hardwareMap);
    }

    @Override
    public void loop() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                follower.pose().heading()

        );

        /*if (gamepad1.y) {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.SHORTSHOT);
            ShooterPID.periodic();
        } else {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.IDLE);
            ShooterPID.periodic();
        }

        if (gamepad1.b) {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.ShortShot);
            ShooterPID.Nectarperiodic();
        } else {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.Idle);
            ShooterPID.Nectarperiodic();
        }

         */

       /* if (gamepad1.y) {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.SHORTSHOT);
            ShooterPID.periodic();
        } else {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.IDLE);
            ShooterPID.periodic();
        }

        */

        /*if (gamepad1.b) {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.ShortShot);
            ShooterPID.Nectarperiodic();
        } else {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.Idle);
            ShooterPID.Nectarperiodic();
        }

         */

        if (gamepad1.y) {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.WALLSHOTREVERSE);
            ShooterPID.Pollenperiodic();
        } else if (gamepad1.x) {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.WALLSHOT);
            ShooterPID.Pollenperiodic();
        } else {
            ShooterPID.setState(ShooterTesting.pollenShooterStates.IDLE);
            ShooterPID.Pollenperiodic();
        }

        if (gamepad1.b) {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.WallShotReverse);
            ShooterPID.Nectarperiodic();
        } else if (gamepad1.a) {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.WallShot);
            ShooterPID.Nectarperiodic();
        } else {
            ShooterPID.setNectarState(ShooterTesting.NectarShooterStates.Idle);
            ShooterPID.Nectarperiodic();
        }

        if (gamepad1.left_bumper) {
            intake.In();
        } else if (gamepad1.right_bumper){
            intake.Shoot();
        } else {
            intake.stop();
        }



        follower.manual(powers);
        follower.update();
        Pose robotPose = follower.pose(); // returns a Pose object

        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        telemetry.addData("Pollen Shooter state", ShooterPID.getCurrentState());
        telemetry.addData("Nectar Shooter State", ShooterPID.getCurrentNectarState());
        telemetry.addData("NectarShooterRPM", ShooterPID.getNectarVelocity());
        telemetry.addData("PollenShooterRPM", ShooterPID.getPollenVelocity());
        telemetry.addData("NectarShooterTargetRPM", ShooterPID.getNectarTargetVelocity());
        telemetry.addData("PollenShooterRPM", ShooterPID.getPollenTargetVelocity());
        telemetry.update();
        // Math.toDegrees() is a built-in java method
    }
}

