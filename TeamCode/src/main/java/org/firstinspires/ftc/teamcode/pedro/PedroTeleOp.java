package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.NectarShooter;
import org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.PollenShooter;

@TeleOp(name = "Pedro TeleOp")
public class PedroTeleOp extends OpMode {

    private Follower follower;

    private IntakeSubsystem intake;

    private NectarShooter NectarShooter;
    private PollenShooter PollenShooter;
    private Servo DropDown;


    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);
        //Shooter = new ShooterSubsystem(hardwareMap);

        NectarShooter = new NectarShooter(hardwareMap);
        PollenShooter = new PollenShooter(hardwareMap);
        DropDown = hardwareMap.get(Servo.class, "DropDown");
        //ShooterPID.Nectarperiodic();
    }

    @Override
    public void loop() {
        DrivePowers powers = ManualDrive.fieldCentric(
                -gamepad1.left_stick_y,
                -gamepad1.left_stick_x,
                -gamepad1.right_stick_x,
                follower.pose().heading()


        );

        if (gamepad1.y) {
            DropDown.setPosition(1);
        } else if (gamepad1.a) {
            DropDown.setPosition(0);
        }

        NectarShooter.Nectarperiodic();

        PollenShooter.Pollenperiodic();


        if (gamepad2.left_bumper) {
            PollenShooter.setState(org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.PollenShooter.pollenShooterStates.WALLSHOTREVERSE);
        } else if (gamepad2.left_trigger > 0.5) {
            PollenShooter.setState(org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.PollenShooter.pollenShooterStates.WALLSHOT);
        } else {
            PollenShooter.setState(org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.PollenShooter.pollenShooterStates.IDLE);
        }

        if (gamepad2.right_bumper) {
            NectarShooter.setNectarState(org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.NectarShooter.NectarShooterStates.WallShotReverse);
        } else if (gamepad2.right_trigger > 0.5) {
            NectarShooter.setNectarState(org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.NectarShooter.NectarShooterStates.WallShot);
        } else {
            NectarShooter.setNectarState(org.firstinspires.ftc.teamcode.pedro.ShooterSubsystems.NectarShooter.NectarShooterStates.Idle);
        }

        if (gamepad2.x) {
            intake.In();
        } else if (gamepad2.b){
            intake.Shoot();
        } else if (gamepad2.y){
            intake.Out();
        } else {
            intake.stop();
        }



        follower.manual(powers);
        follower.update();
        Pose robotPose = follower.pose(); // returns a Pose object

        telemetry.addData("Robot X", robotPose.x());
        telemetry.addData("Robot Y", robotPose.y());
        telemetry.addData("Robot Heading", Math.toDegrees(robotPose.heading()));
        telemetry.addData("Pollen Shooter state", PollenShooter.getCurrentState());
        telemetry.addData("Nectar Shooter State", NectarShooter.getCurrentNectarState());
        telemetry.addData("NectarShooterRPM", NectarShooter.getNectarVelocity());
        telemetry.addData("PollenShooterRPM", PollenShooter.getPollenVelocity());
        telemetry.addData("NectarShooterTargetRPM", NectarShooter.getNectarTargetVelocity());
        telemetry.addData("PollenShooterRPM", PollenShooter.getPollenTargetVelocity());
        telemetry.update();
        // Math.toDegrees() is a built-in java method
    }
}

