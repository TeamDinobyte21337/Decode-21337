package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Autonomous(name = "RedAuto", group = "LinearOpMode")
public class RedAuto extends LinearOpMode {

    DcMotorEx rL;
    DcMotorEx rR;
    DcMotorEx fL;
    DcMotorEx fR;
    //DcMotorEx pickUpMotor;
    DcMotorEx Intake;

    DcMotorEx launcherMotor;
    DcMotorEx launcherMotor2;
    Servo leftServo;
    Servo rightServo;
    Servo topServoL;
    Servo topServoR;
    Servo Hand;


    public void runOpMode() {
        fR = hardwareMap.get(DcMotorEx.class, "rightFrontMotor");
        fL = hardwareMap.get(DcMotorEx.class, "leftFrontMotor");
        rR = hardwareMap.get(DcMotorEx.class, "rightBackMotor");
        rL = hardwareMap.get(DcMotorEx.class, "leftBackMotor");

        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcherMotor");
        launcherMotor.setDirection(DcMotorEx.Direction.FORWARD);
        launcherMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        launcherMotor2 = hardwareMap.get(DcMotorEx.class, "launcherMotor2");
        launcherMotor2.setDirection(DcMotorEx.Direction.REVERSE);
        launcherMotor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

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

        waitForStart();
        while (opModeIsActive()) {
            //launcherMotor.setPower(0.7);
            //launcherMotor2.setPower(0.7);
            lift();
           // sleep(100);
            store();
            sleep(500);
            launcherMotor.setPower(0.7);
            launcherMotor2.setPower(0.7);
            //launcherMotor.setPower(0.7);
            // launcherMotor2.setPower(0.7);
            straight(-940,1);
            // sleep(100);
            // turn(1800,1);
            //launcherMotor.setPower(0.7);
            //launcherMotor2.setPower(0.7);
            // sleep(1000);
            //lift();
            launch();
            turn(-420,1);
            reset();
            //sleep(100);
            strafe(1300,0.7);
            sleep(100);
            launcherMotor.setPower(0);
            launcherMotor2.setPower(0);
            Intake.setPower(1);
            straight(510,1);
            strafe(50,1);
            //reset();
            //sleep(100);
            // straight(150,1);
            //turn(-800,1);
            //sleep(100);
            //Intake.setPower(1); // first ball
            // straight(360,1);
            //lift();
            //straight(360,1);
            sleep(500);
            store();
            sleep(100);
            straight(360,1);
            Intake.setPower(0);
            sleep(100);
            launcherMotor.setPower(.7);
            launcherMotor2.setPower(.7);
            straight(-570,1);
            // sleep(100);
            turn(420,1);
            strafe(-1300,0.7);
            //sleep(100);
            //strafe(300,1);
            //sleep(100);
            //launcherMotor.setPower(.7);
            //launcherMotor2.setPower(.7);
            sleep(100);
            launch();
            sleep(100);
            reset();
            strafe(1600,1);
            sleep(200000000);
        }

    }

    public void drive(int rB, int lB, int rF, int lF, double power) {

        rR.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        rL.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        fR.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        fL.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        rR.setTargetPosition(rB);
        rL.setTargetPosition(lB);
        fR.setTargetPosition(rF);
        fL.setTargetPosition(lF);

        rR.setPower(power);
        rL.setPower(power);
        fR.setPower(power);
        fL.setPower(power);

        rR.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        rL.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        fR.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        fL.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);

        // Blocking While Loop: doesn't break until all 4 motors have stopped moving
        // Sets power of motors to 0 after the loop breaks

        while (opModeIsActive() && (rR.isBusy() || rL.isBusy() || fR.isBusy() || fL.isBusy())) {
            idle();
        }
        rR.setPower(0);
        rL.setPower(0);
        fR.setPower(0);
        fL.setPower(0);
    }
    public void launch () {
        Hand.setPosition(0.6);
        sleep(500);
        topServoL.setPosition(0.75);
        topServoR.setPosition(0.1);
        sleep(500);
        leftServo.setPosition(0.8);
        rightServo.setPosition(0.25);
        sleep(200);
        topServoL.setPosition(0.6);
        sleep(200);
        topServoR.setPosition(0.4);
        sleep(1500);
        Intake.setDirection(DcMotorSimple.Direction.FORWARD);
        Intake.setPower(1);
        sleep(2000);
        Intake.setPower(0);
        Intake.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void reset () {
        topServoR.setPosition(0.15);
        sleep(200);
        Hand.setPosition(0.42);
        sleep(200);
        topServoL.setPosition(0.6);
        sleep(200);
        leftServo.setPosition(.6);
        rightServo.setPosition(.65);
    }

    public void lift () {
        Hand.setPosition(0.7);
        sleep(1000); //500
        Hand.setPosition(0.42);
    }

    public void store () {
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

    public void straight(int dir, double power){
        drive(dir,-dir,dir,-dir, power);
    }

    public void strafe(int dir,double power){
        drive(dir,dir,-dir,-dir, power);
    }

    public void turn(int trn,double power){
        drive(trn,trn,trn,trn,power);
    }
}
