package org.firstinspires.ftc.teamcode.autonomous;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class AutoPathsRight {

    private static final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75);

    public static final Pose start = poseFactory.of(58.4317, 12.0528, 270);
    public static final Pose startPosToFlower1Pos = poseFactory.of(12.2919, 46.7073, 180);
    public static final Pose startPosToFlower1PosControl1 = poseFactory.of(55.9577, 31.5325, 0);
    public static final Pose startPosToFlower1PosControl2 = poseFactory.of(26.1366, 49.5218, 0);
    public static final Pose flower1PosToStartPosStart = poseFactory.of(12.2919, 46.7073, 180);
    public static final Pose flower1PosToStartPos = poseFactory.of(58.428, 10.2981, 270);
    public static final Pose startPosToFlower2PosStart = poseFactory.of(58.428, 10.2981, 270);
    public static final Pose startPosToFlower2Pos = poseFactory.of(46.2838, 129.1162, 90);
    public static final Pose startPosToFlower2PosControl1 = poseFactory.of(69.1748, 56.2477, 0);
    public static final Pose startPosToFlower2PosControl2 = poseFactory.of(75.554, 110.52, 0);
    public static final Pose startPosToFlower2PosControl3 = poseFactory.of(58.2066, 94.5867, 0);
    public static final Pose startPosToFlower2PosControl4 = poseFactory.of(45.3447, 106.6722, 0);
    public static final Pose flower2PosToShootPosStart = poseFactory.of(46.2838, 129.1162, 90);
    public static final Pose flower2PosToShootPos = poseFactory.of(58.2615, 128.8227, 90);
    public static final Pose flower2PosToShootPosControl1 = poseFactory.of(44.5218, 114.2942, 0);
    public static final Pose shootPosToEndPosStart = poseFactory.of(58.2615, 128.8227, 90);
    public static final Pose shootPosToEndPos = poseFactory.of(11.6898, 92.3517, 0);

    public static Path startPosToFlower1Pos() {
        return Paths.curve(start, startPosToFlower1PosControl1, startPosToFlower1PosControl2, startPosToFlower1Pos).linear(start, startPosToFlower1Pos);
    }

    public static Path flower1PosToStartPos() {
        return Paths.line(flower1PosToStartPosStart, flower1PosToStartPos).linear(flower1PosToStartPosStart, flower1PosToStartPos);
    }

    public static Path startPosToFlower2Pos() {
        return Paths.curve(startPosToFlower2PosStart, startPosToFlower2PosControl1, startPosToFlower2PosControl2, startPosToFlower2PosControl3, startPosToFlower2PosControl4, startPosToFlower2Pos).linear(startPosToFlower2PosStart, startPosToFlower2Pos);
    }

    public static Path flower2PosToShootPos() {
        return Paths.curve(flower2PosToShootPosStart, flower2PosToShootPosControl1, flower2PosToShootPos).linear(flower2PosToShootPosStart, flower2PosToShootPos);
    }

    public static Path shootPosToEndPos() {
        return Paths.line(shootPosToEndPosStart, shootPosToEndPos).linear(shootPosToEndPosStart, shootPosToEndPos);
    }
}