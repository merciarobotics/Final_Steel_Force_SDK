package org.firstinspires.ftc.teamcode.autonomous;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static com.pedropathing.ivy.commands.Commands.*;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.PollenMotor;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeMotor;
import org.firstinspires.ftc.teamcode.mechanisms.PollenTransferMotor;
import org.firstinspires.ftc.teamcode.mechanisms.Servos;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Right Side Auto", group = "Autonomous")
public class MecanumDriveRight extends OpMode {
    private Follower follower;
    IntakeMotor intakeMotor = new IntakeMotor();
    PollenMotor pollenMotor = new PollenMotor();
    Servos servos = new Servos();
    PollenTransferMotor pollenTransferMotor = new PollenTransferMotor();

    int targetFlywheelRPM = 0;

    public Command autoRoutine() {
        return sequential(
                instant(() -> targetFlywheelRPM = 2700),
                waitUntil(() -> pollenMotor.getRPM() >= 2650),
                instant(() -> pollenTransferMotor.setPollenTransferMotor(1)),
                instant(() -> servos.setBeltServo(1)),

                waitMs(3000),

                parallel(
                        follow(follower, AutoPathsRight.startPosToFlower1Pos()),
                        instant(() -> targetFlywheelRPM = 0),
                        instant(() -> pollenTransferMotor.setPollenTransferMotor(0)),
                        instant(() -> servos.setArmServo(1)),
                        instant(() -> intakeMotor.setIntakePower(1))
                ),

                waitMs(1500),

                parallel(
                        follow(follower, AutoPathsRight.flower1PosToStartPos()),
                        instant(() -> servos.setArmServo(0)),
                        instant(() -> intakeMotor.setIntakePower(0)),
                        instant(() -> servos.setBeltServo(0)),
                        instant(() -> targetFlywheelRPM = 2700)
                ),

                instant(() -> pollenTransferMotor.setPollenTransferMotor(1)),
                instant(() -> servos.setBeltServo(1)),

                waitMs(3000),

                parallel(
                        follow(follower, AutoPathsRight.startPosToFlower2Pos()),
                        instant(() -> targetFlywheelRPM = 0),
                        instant(() -> pollenTransferMotor.setPollenTransferMotor(0)),
                        instant(() -> servos.setArmServo(1)),
                        instant(() -> intakeMotor.setIntakePower(1))
                ),

                waitMs(1500),

                parallel(
                        follow(follower, AutoPathsRight.flower2PosToShootPos()),
                        instant(() -> servos.setArmServo(0)),
                        instant(() -> intakeMotor.setIntakePower(0)),
                        instant(() -> servos.setBeltServo(0)),
                        instant(() -> targetFlywheelRPM = 2700)
                ),

                instant(() -> pollenTransferMotor.setPollenTransferMotor(1)),
                instant(() -> servos.setBeltServo(1)),

                waitMs(3000),

                parallel(
                        follow(follower, AutoPathsRight.shootPosToEndPos()),
                        instant(() -> targetFlywheelRPM = 0),
                        instant(() -> pollenTransferMotor.setPollenTransferMotor(0)),
                        instant(() -> servos.setArmServo(0)),
                        instant(() -> servos.setBeltServo(0)),
                        instant(() -> intakeMotor.setIntakePower(0))
                )
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(AutoPathsRight.start);
        follower.update();

        intakeMotor.init(hardwareMap);
        pollenMotor.initPIDF(hardwareMap);
        servos.init(hardwareMap);
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        if (targetFlywheelRPM > 0) {
            pollenMotor.setMotorRPM(targetFlywheelRPM);
        } else {
            pollenMotor.setPollenMotor(0);
        }

        telemetry.addData("x", follower.pose().x());
        telemetry.addData("y", follower.pose().y());
        telemetry.addData("heading", follower.pose().heading());

        telemetry.addData("Pollen Motor RPM", pollenMotor.getRPM());

        if (follower.currentPath() != null) {
            telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
            telemetry.addData("Path number", follower.pathIndex());
        }

        telemetry.update();
    }
}
