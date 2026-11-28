/*package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ShooterSubsystem {

    private DcMotor smallshooter;
    private DcMotor bigshooter;

    public ShooterSubsystem(HardwareMap hardwareMap) {
        smallshooter = hardwareMap.get(DcMotor.class, "smallshooter");
        bigshooter = hardwareMap.get(DcMotor.class, "bigshooter");
    }

    public void Shoot() {
        smallshooter.setPower(1);
    }

    public void ShootBig() {
        bigshooter.setPower(-1);
    }

    public void SmallShooterstop() {
        smallshooter.setPower(0);
        //bigshooter.setPower(0);
    }
    public void BigShooterstop() {
        //smallshooter.setPower(0);
        bigshooter.setPower(0);
    }



}

 */