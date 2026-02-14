package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Autonomous(name = "FarRed", group = "LinearOpMode")
public class FarRed extends LinearOpMode {

    DcMotorEx rL;
    DcMotorEx rR;
    DcMotorEx fL;
    DcMotorEx fR;
    //DcMotorEx pickUpMotor;
    DcMotorEx Intake;

    DcMotorEx launcherMotor;
    DcMotorEx launcherMotor2;
    DcMotorEx flywheel;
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


        Intake = hardwareMap.get(DcMotorEx.class, "Intake");
        Intake.setDirection(DcMotorEx.Direction.REVERSE);


        // servo mapping
        leftServo = hardwareMap.get(Servo.class, "leftServo");
        rightServo = hardwareMap.get(Servo.class, "rightServo");
        topServoL = hardwareMap.get(Servo.class, "topServoL");
        topServoR = hardwareMap.get(Servo.class, "topServoR");
        Hand = hardwareMap.get(Servo.class, "Hand");

        store();

        waitForStart();
        while (opModeIsActive()) {
            //launcherMotor.setPower(1);
            //launcherMotor2.setPower(1);
            motor();
            sleep(1300);
            launch();
            turn(-600,1);
            stopMotor();
            //launcherMotor.setPower(0);
            //launcherMotor2.setPower(0);
            //reset();
           // store();
            Intake.setPower(1);
            straight(1600,1);
            Intake.setPower(0);
            //sleep(500);
            straight(-1600,1);
           // launcherMotor.setPower(0.9);
           // launcherMotor2.setPower(0.9);
            motor();
            turn(600,1);
            sleep(500);
            launch();
            turn(-620,1);
            //launcherMotor.setPower(0);
            //launcherMotor2.setPower(0);
            //reset();
           // store();
            stopMotor();
            Intake.setPower(1);
            straight(1600,1);
            Intake.setPower(0);
            //sleep(500);
            straight(-1600,1);
            //launcherMotor.setPower(0.8);
           // launcherMotor2.setPower(0.8);
            motor();
            turn(600,1);
            //sleep(700);
            launch();
            strafe(-600,1);
            stopMotor();
           // launcherMotor.setPower(0);
           // launcherMotor2.setPower(0);
            //strafe(-600,1);
            //reset();
           // store();
            sleep(3000000);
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
        topServoR.setPosition(0.4) ;
    //launcherMotor.setPower(0.9);
     //  launcherMotor2.setPower(0.9);
        launcherMotor.setVelocity(1100);
        launcherMotor2.setVelocity(1100);
        flywheel.setVelocity(1000);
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

    public void motor (){
        //launcherMotor.setPower(1);
      //  launcherMotor2.setPower(1);
      //  flywheel.setPower(0.6);
        launcherMotor.setVelocity(1380);
        launcherMotor2.setVelocity(1380);
        flywheel.setVelocity(800);
    }

    public void stopMotor (){
       // launcherMotor.setPower(0);
       // launcherMotor2.setPower(0);
      //  flywheel.setPower(0);
        launcherMotor.setVelocity(0);
        launcherMotor2.setVelocity(0);
        flywheel.setVelocity(0);
        reset();
        store();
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
