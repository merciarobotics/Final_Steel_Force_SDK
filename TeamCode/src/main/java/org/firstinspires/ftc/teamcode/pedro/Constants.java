package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.OTOSConfig;
import com.pedropathing.revhub.localizers.OTOSLocalizer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static MecanumConfig driveConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("FL");
                c.backLeftName.set("BL");
                c.frontRightName.set("FR");
                c.backRightName.set("BR");

                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
            }
    );

    public static OTOSConfig localizerConfig = new OTOSConfig(c -> {
        c.name.set("otos");
        c.linearScalar.set(-0.9923185692995529);
        c.angularScalar.set(-0.9923892995914504);
        c.offset.set(new Pose(1.3535367734042045, 3.678979452276382));
        c.linearUnit.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.23034067182815707);
                Controller secondaryTranslationalForward = Controller.proportional(0.08510472342439791);
                Controller primaryTranslationalLateral = Controller.proportional(0.413671919358083);
                Controller secondaryTranslationalLateral = Controller.proportional(0.15284072068555088);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.02233937844517318));
                c.brake.set(Controller.proportionalFeedforward(0.018988471678397203));

                c.headingFeedback.set(Controller.proportional(1.3154744613615499));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.037990801949991514, 0.01780980213038007));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06213207916458867, 0.06394687976246403));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.002415155214059981, 0.002381163763850998));

                c.maxAchievableForwardVelocity.set(50.773079014519325);
                c.maxAchievableStrafeVelocity.set(41.86524097352768);
                c.naturalForwardDeceleration.set(76.21805589201327);
                c.naturalStrafeDeceleration.set(97.58783789918976);
            }
    );


    public static Follower create(HardwareMap h) {
        return new Follower(
                new OTOSLocalizer(h, localizerConfig),
                new Mecanum(h, driveConfig),
                new Foresight(foresightConfig)
        );
    }
}