package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

@Autonomous(name = "RedAuto2", group = "LinearOpMode")
public class RedAuto2 extends LinearOpMode {

    DcMotorEx leftFrontMotor, rightFrontMotor, leftBackMotor, rightBackMotor;

    DcMotorEx Intake;
    DcMotorEx launcherMotor, launcherMotor2;
    Servo leftServo, rightServo, topServoL, topServoR, Hand;

    ColorSensor colorSensor;

    VisionPortal visionPortal;
    AprilTagProcessor aprilTag;

    enum StartPosition { LEFT, CENTER, RIGHT }
    StartPosition detectedPosition = StartPosition.CENTER;

    double kP = 0.004; // proportional gain for encoder correction
    double kI = 0;     // optional integral
    double kD = 0;     // optional derivative

    @Override
    public void runOpMode() {

        initHardware();
        initCamera();

        telemetry.addLine("Detecting start position...");
        telemetry.update();

        // Detect start position BEFORE start
        while (!isStarted() && !isStopRequested()) {
            detectStartPosition();
            detectColorMarker();
            telemetry.addData("Tag Position", detectedPosition);
            telemetry.addData("Color Marker", colorSensor.red() + "/" + colorSensor.blue() + "/" + colorSensor.green());
            telemetry.update();
        }

        waitForStart();
        if (!opModeIsActive()) return;

        // === AUTONOMOUS PATH ===
        runBaseAuto();

        // Adjust based on color marker after base auto
        if (colorSensor.red() > colorSensor.blue()) strafePID(-300, 0.6);
        else if (colorSensor.blue() > colorSensor.red()) strafePID(300, 0.6);

        // Adjust based on AprilTag
        if (detectedPosition == StartPosition.LEFT) strafePID(300, 0.6);
        else if (detectedPosition == StartPosition.RIGHT) strafePID(-300, 0.6);

        stopAllMotors();
    }

    // === HARDWARE INIT ===
    private void initHardware() {
        rightFrontMotor = hardwareMap.get(DcMotorEx.class, "rightFrontMotor");
        leftFrontMotor = hardwareMap.get(DcMotorEx.class, "leftFrontMotor");
        rightBackMotor = hardwareMap.get(DcMotorEx.class, "rightBackMotor");
        leftBackMotor = hardwareMap.get(DcMotorEx.class, "leftBackMotor");

        leftFrontMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBackMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcherMotor");
        launcherMotor2 = hardwareMap.get(DcMotorEx.class, "launcherMotor2");
        launcherMotor2.setDirection(DcMotorSimple.Direction.REVERSE);

        Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        Intake.setDirection(DcMotorSimple.Direction.REVERSE);

        leftServo = hardwareMap.get(Servo.class, "leftServo");
        rightServo = hardwareMap.get(Servo.class, "rightServo");
        topServoL = hardwareMap.get(Servo.class, "topServoL");
        topServoR = hardwareMap.get(Servo.class, "topServoR");
        Hand = hardwareMap.get(Servo.class, "Hand");

        colorSensor = hardwareMap.get(ColorSensor.class, "colorSensor");
    }

    // === CAMERA INIT ===
    private void initCamera() {
        aprilTag = new AprilTagProcessor.Builder().build();
        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam1"))
                .addProcessor(aprilTag)
                .build();
    }

    // === DETECT START POSITION ===
    private void detectStartPosition() {
        List<AprilTagDetection> detections = aprilTag.getDetections();
        if (!detections.isEmpty()) {
            int id = detections.get(0).id;
            if (id == 1) detectedPosition = StartPosition.LEFT;
            else if (id == 2) detectedPosition = StartPosition.CENTER;
            else if (id == 3) detectedPosition = StartPosition.RIGHT;
        } else detectedPosition = StartPosition.CENTER;
    }

    // === DETECT COLOR ===
    private void detectColorMarker() {
        telemetry.addData("Red", colorSensor.red());
        telemetry.addData("Blue", colorSensor.blue());
        telemetry.addData("Green", colorSensor.green());
    }

    // === BASE AUTO PATH WITH COLOR CHECK ===
    private void runBaseAuto() {
        lift();
        store();
        sleep(500);

        launcherMotor.setPower(0.7);
        launcherMotor2.setPower(0.7);

        straightPID(940, 1);
        launch();

        turnPID(-420, 1);
        reset();

        strafePID(1300, 0.7);

        launcherMotor.setPower(0);
        launcherMotor2.setPower(0);

        // Intake with color check
        Intake.setPower(1);
        straightPID(-510, 1);

        // Continuously check color during collection
        if (!isCorrectColor()) {
            Intake.setPower(0);
            telemetry.addLine("Wrong color detected! Stopping Intake");
            telemetry.update();
        } else {
            telemetry.addLine("Correct color collected!");
            telemetry.update();
        }

        strafePID(-50, 1);

        sleep(-500);
        store();

        straightPID(-360, 1);
        Intake.setPower(0);

        launcherMotor.setPower(0.7);
        launcherMotor2.setPower(0.7);

        straightPID(570, 1);
        turnPID(420, 1);
        strafePID(-1300, 0.7);

        launch();
        reset();

        strafePID(-1600, 1);
    }

    // === COLOR HELPER ===
    private boolean isCorrectColor() {
        // For Blue side, collect blue game pieces
        return colorSensor.blue() > colorSensor.red();
    }

    // === PID DRIVE METHODS ===
    public void straightPID(int ticks, double power) { pidDrive(ticks, -ticks, ticks, -ticks, power); }
    public void strafePID(int ticks, double power) { pidDrive(ticks, ticks, -ticks, -ticks, power); }
    public void turnPID(int ticks, double power) { pidDrive(ticks, ticks, ticks, ticks, power); }

    private void pidDrive(int rB, int lB, int rF, int lF, double power) {

        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        rightBackMotor.setTargetPosition(rB);
        leftBackMotor.setTargetPosition(lB);
        rightFrontMotor.setTargetPosition(rF);
        leftFrontMotor.setTargetPosition(lF);

        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);

        rightBackMotor.setPower(power);
        leftBackMotor.setPower(power);
        rightFrontMotor.setPower(power);
        leftFrontMotor.setPower(power);

        while (opModeIsActive() &&
                (rightBackMotor.isBusy() || leftBackMotor.isBusy() || rightFrontMotor.isBusy() || leftFrontMotor.isBusy())) {

            // PID correction for straight movement
            int rAvg = (rightBackMotor.getCurrentPosition() + leftBackMotor.getCurrentPosition()) / 2;
            int fAvg = (rightFrontMotor.getCurrentPosition() + leftFrontMotor.getCurrentPosition()) / 2;
            int error = rAvg - fAvg;

            double correction = kP * error;

            rightBackMotor.setPower(power - correction);
            leftBackMotor.setPower(power - correction);
            rightFrontMotor.setPower(power + correction);
            leftFrontMotor.setPower(power + correction);

            idle();
        }

        stopDriveMotors();
    }

    // === DRIVE WRAPPERS ===
    public void drive(int rB, int lB, int rF, int lF, double power) {
        rightBackMotor.setTargetPosition(rB);
        leftBackMotor.setTargetPosition(lB);
        rightFrontMotor.setTargetPosition(rF);
        leftFrontMotor.setTargetPosition(lF);
        rightBackMotor.setPower(power);
        leftBackMotor.setPower(power);
        rightFrontMotor.setPower(power);
        leftFrontMotor.setPower(power);
    }

    // === MECHANISMS ===
    public void launch() {
        Hand.setPosition(0.6);
        sleep(500);
        topServoL.setPosition(0.75);
        topServoR.setPosition(0.1);
        sleep(500);
        leftServo.setPosition(0.8);
        rightServo.setPosition(0.25);
        sleep(200);
        topServoL.setPosition(0.6);
        topServoR.setPosition(0.4);
        Intake.setDirection(DcMotorSimple.Direction.FORWARD);
        Intake.setPower(1);
        sleep(2000);
        Intake.setPower(0);
        Intake.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void reset() {
        topServoR.setPosition(0.15);
        Hand.setPosition(0.42);
        topServoL.setPosition(0.6);
        leftServo.setPosition(.6);
        rightServo.setPosition(.65);
    }

    public void lift() {
        Hand.setPosition(0.7);
        sleep(1000);
        Hand.setPosition(0.42);
    }

    public void store() {
        Hand.setPosition(0.7);
        sleep(500);
        rightServo.setPosition(0.9);
        sleep(200);
        leftServo.setPosition(0.38);
        sleep(500);
        Hand.setPosition(0.42);
        topServoR.setPosition(0.4);
        topServoL.setPosition(0.6);
    }

    // === HELPERS ===
    private void stopDriveMotors() {
        rightBackMotor.setPower(0);
        leftBackMotor.setPower(0);
        rightFrontMotor.setPower(0);
        leftFrontMotor.setPower(0);
    }

    private void stopAllMotors() {
        stopDriveMotors();
        Intake.setPower(0);
        launcherMotor.setPower(0);
        launcherMotor2.setPower(0);
    }
}
