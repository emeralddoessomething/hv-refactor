package org.hivevisionftc.vision;

import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.hivevisionftc.vision.VisionDrivers.LimelightDriver;
import org.hivevisionftc.vision.VisionDrivers.WebcamDriver;

import java.util.List;

public class HiveVision {
    VisionConfig visionConfig;
    LimelightDriver limelightDriver;
    WebcamDriver webcamDriver;

    public HiveVision(Limelight3A limelight, VisionConfig visionConfig) {
        this.visionConfig = visionConfig;
        limelightDriver = new LimelightDriver(limelight, visionConfig);
    }

    public List<Detection> fetchLimelightDetections(Location robotLocation) {
        return limelightDriver.fetchLatestDetections(robotLocation);
    }

    public HiveVision(WebcamName webcam, VisionConfig visionConfig) {
        this.visionConfig = visionConfig;
        webcamDriver = new WebcamDriver(webcam, visionConfig);
    }

    public List<Detection> fetchWebcamDetections(Location robotLocation) {
        return webcamDriver.fetchLatestDetections(robotLocation);
    }

    public LimelightDriver getLimelightDriver() {
        return limelightDriver;
    }
    public WebcamDriver getWebcamDriver() {
        return webcamDriver;
    }
}
