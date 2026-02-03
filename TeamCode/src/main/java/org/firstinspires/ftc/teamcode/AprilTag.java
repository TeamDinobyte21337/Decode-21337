package org.firstinspires.ftc.teamcode;

import android.util.Size;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

@Autonomous(name = "AprilTag")
public class AprilTag extends LinearOpMode {

    private VisionPortal visionPortal;
    private AprilTagProcessor aprilTag;

    public final boolean calibratedCamera = false;

    public double fx = 0;
    public double fy = 0;
    public double cx = 0;
    public double cy = 0;


    @Override
    public void runOpMode() throws InterruptedException{
        if(calibratedCamera){
            aprilTag = AprilTagProcessor.easyCreateWithDefaults();
        } else {
            aprilTag = new AprilTagProcessor.Builder().setLensIntrinsics(fx, fy, cx, cy).build();
        }


        // Create AprilTag processor
        aprilTag = new AprilTagProcessor.Builder().build();

        // Build the VisionPortal with webcam and live camera monitor enabled
        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam1")) // must match robot config name
                .addProcessor(aprilTag)
                .setCameraResolution(new Size(640,480))
                .build();


        telemetry.addLine("Initialized. Waiting for start...");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
                // Get latest detections
            List<AprilTagDetection> detections = aprilTag.getDetections();

            if (!detections.isEmpty()) {
                for (AprilTagDetection tag : detections) {
                    telemetry.addData("Tag ID", tag.id);
                    telemetry.addData("X", tag.ftcPose.x);
                    telemetry.addData("Y", tag.ftcPose.y);
                    telemetry.addData("Heading", tag.ftcPose.yaw);
                }
            } else {
                telemetry.addLine("No tags detected");
            }

            telemetry.update();
        }

        // Close vision when OpMode ends
        visionPortal.close();
    }
}