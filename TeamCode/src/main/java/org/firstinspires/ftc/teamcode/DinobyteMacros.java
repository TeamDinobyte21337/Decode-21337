package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "DinobyteMacros", group = "LinearOpMode")
public class DinobyteMacros extends LinearOpMode {

    DcMotorEx leftBackMotor;
    DcMotorEx rightBackMotor;
    DcMotorEx leftFrontMotor;
    DcMotorEx rightFrontMotor;
    //DcMotorEx pickUpMotor;
    DcMotorEx Intake;

    DcMotorEx launcherMotor;
    DcMotorEx launcherMotor2;
    DcMotorEx flywheel;
    Servo leftServo;
    Servo rightServo;
    Servo Hand;
    Servo topServoL;
    Servo topServoR;

    public void runOpMode() {
        waitForStart();

        // hardware mapping (make sure the robot can read them, recognize the existence of the hardware)

        // motor mapping
        leftBackMotor = hardwareMap.get(DcMotorEx.class, "leftBackMotor");
        leftBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftBackMotor.setDirection(DcMotorEx.Direction.FORWARD);
        leftBackMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        rightBackMotor = hardwareMap.get(DcMotorEx.class, "rightBackMotor");
        rightBackMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightBackMotor.setDirection(DcMotorEx.Direction.FORWARD);
        rightBackMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        leftFrontMotor = hardwareMap.get(DcMotorEx.class, "leftFrontMotor");
        leftFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        leftFrontMotor.setDirection(DcMotorEx.Direction.REVERSE);
        leftFrontMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        rightFrontMotor = hardwareMap.get(DcMotorEx.class, "rightFrontMotor");
        rightFrontMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setDirection(DcMotorEx.Direction.REVERSE);
        rightFrontMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcherMotor");
        launcherMotor.setDirection(DcMotorEx.Direction.FORWARD);
        launcherMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        launcherMotor.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        launcherMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        launcherMotor2 = hardwareMap.get(DcMotorEx.class, "launcherMotor2");
        launcherMotor2.setDirection(DcMotorEx.Direction.REVERSE);
        launcherMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        launcherMotor2.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        launcherMotor2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);


        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setDirection(DcMotorEx.Direction.FORWARD);
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheel.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        launcherMotor.setVelocityPIDFCoefficients(10, 0, 0, 11.7);
        launcherMotor2.setVelocityPIDFCoefficients(10, 0, 0, 11.7);
        flywheel.setVelocityPIDFCoefficients(10, 0, 0, 11.7);

        //pickUpMotor = hardwareMap.get(DcMotorEx.class, "pickUpMotor");
        //pickUpMotor.setDirection(DcMotorEx.Direction.REVERSE);

        Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        Intake.setDirection(DcMotorEx.Direction.REVERSE);


        // servo mapping
        leftServo = hardwareMap.get(Servo.class, "leftServo");
        rightServo = hardwareMap.get(Servo.class, "rightServo");
        topServoL = hardwareMap.get(Servo.class, "topServoL");
        topServoR = hardwareMap.get(Servo.class, "topServoR");
        Hand = hardwareMap.get(Servo.class, "Hand");


        while (opModeIsActive()) {

           // telemetry.addData("Target", 2800);
            telemetry.addData("Launcher 1 Velocity", launcherMotor.getVelocity());
            telemetry.addData("Launcher 2 Velocity", launcherMotor2.getVelocity());
            telemetry.update();

            double drive = gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double turn = gamepad1.right_stick_x;

            leftBackMotor.setPower(drive + strafe - turn);
            rightBackMotor.setPower(-drive + strafe - turn);
            leftFrontMotor.setPower(-drive + strafe + turn);
            rightFrontMotor.setPower(drive + strafe + turn);

            double forward = 0.4 * gamepad2.left_stick_y;  // range: 0 to 1
            //double reverse = 0.4*gamepad2.left_trigger;

            //double power = forward - reverse;

            //pickUpMotor.setPower(forward);


            double intake = gamepad2.right_stick_y;

            Intake.setPower(intake);

            if (gamepad2.right_bumper) {
             //   launcherMotor.setPower(0.9);
                //launcherMotor2.setPower(0.9);
               // flywheel.setPower(0.7);
                launcherMotor.setVelocity(1300);
                launcherMotor2.setVelocity(1300);

                flywheel.setVelocity(800);


                //flywheel.setPower(0.65);
            }

            if (gamepad1.right_bumper) {
                launcherMotor.setPower(0.8);
                launcherMotor2.setPower(0.8);
                flywheel.setPower(0.6);
            }

            if (gamepad2.left_bumper) {
              //  launcherMotor.setPower(0);
               // launcherMotor2.setPower(0);
              //  flywheel.setPower(0);
                launcherMotor.setVelocity(0);
                launcherMotor2.setVelocity(0);
                flywheel.setVelocity(0);
               // flywheel.setPower(0);
            }


            if (gamepad2.y) {
                reset();
            }

            if (gamepad2.b) {
                lift();
            }

            if (gamepad2.x) {
                launch();
            }

            if (gamepad2.a) {
                store();
            }
        }
    }

    public void launch() {
        Hand.setPosition(0.6);
        sleep(500);
        topServoL.setPosition(0.75);
        topServoR.setPosition(0.1);
        sleep(500);
        leftServo.setPosition(0.8);
        rightServo.setPosition(0.25);
        sleep(200);
       // launcherMotor.setPower(1);
       // launcherMotor2.setPower(1);
        flywheel.setVelocity(1000);
        //flywheel.setPower(0.7);
        topServoL.setPosition(0.6);
        sleep(200);
        topServoR.setPosition(0.4);
    }

    public void reset() {
        topServoR.setPosition(0.15);
        sleep(200);
        Hand.setPosition(0.42);
        sleep(200);
        topServoL.setPosition(0.6);
        sleep(200);
        leftServo.setPosition(.6);
        rightServo.setPosition(.65);
    }

    public void lift() {
        Hand.setPosition(0.7);
        sleep(1000); //500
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
        sleep(400);
        topServoR.setPosition(0.4);
        sleep(200);
        topServoL.setPosition(0.6);
    }
}