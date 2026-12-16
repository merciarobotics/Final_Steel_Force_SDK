package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class PollenTransferMotor {
    private DcMotor pollenTransferMotor;

    public void init(HardwareMap hwMap) {
        pollenTransferMotor = hwMap.get(DcMotor.class, "pollen_transfer_motor");
    }

    public void setPollenTransferMotor(double power) {
        pollenTransferMotor.setPower(power);
    }
}
