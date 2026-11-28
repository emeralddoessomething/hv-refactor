package org.hivevisionftc.vision;

import com.qualcomm.hardware.limelightvision.Limelight3A;

import org.hivevisionftc.vision.VisionDrivers.LimelightDriver;

import java.util.ArrayList;
import java.util.List;

public class HiveVision {
    Limelight3A limelight;
    VisionConfig visionConfig;
    LimelightDriver limelightDriver;

    public HiveVision(Limelight3A limelight, VisionConfig visionConfig) {
        this.limelight = limelight;
        this.visionConfig = visionConfig;
        limelightDriver = new LimelightDriver(limelight, visionConfig);
    }

    public List<Detection> fetchLimelightDetections(Location robotLocation) {
        return limelightDriver.fetchLatestDetections(robotLocation);
    }
}
