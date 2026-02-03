
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name = "AutoRight")
public class AutoRight extends LinearOpMode {
    DcMotor fR;
    DcMotor fL;
    DcMotor rR;
    DcMotor rL;
    DcMotorEx launcherMotor;
    Servo topRightHolderServo;
    Servo topLeftHolderServo;
    Servo leftHolderServo;
    Servo rightHolderServo;


    @Override
    public void runOpMode() throws InterruptedException {
        fR = hardwareMap.get(DcMotorEx.class,"rightFrontMotor");
        fL = hardwareMap.get(DcMotorEx.class,"leftFrontMotor");
        rR = hardwareMap.get(DcMotorEx.class,"rightBackMotor");
        rL = hardwareMap.get(DcMotorEx.class,"leftBackMotor");

        //if (isStopRequested()) return;
        waitForStart();
        while (opModeIsActive()) {
            straight(4600, 0.7);
            sleep(1000);
            leftHolderServo.setPosition(0);
            rightHolderServo.setPosition(1);
            sleep(1000);
            turn(1250,0.5);
            sleep(1000);
            launcherMotor.setPower(0.8);
            sleep(3000);
            leftHolderServo.setPosition(0.6);
            rightHolderServo.setPosition(0.4);
            sleep(2000);
            topLeftHolderServo.setPosition(0.3);
            topRightHolderServo.setPosition(1);
            sleep(1000);
            leftHolderServo.setPosition(1);
            rightHolderServo.setPosition(0);
            sleep(1000);
            leftHolderServo.setPosition(0);
            rightHolderServo.setPosition(1);
            sleep(500);
            launcherMotor.setPower(0);
            sleep(1000);
            strafe(-2000,0.5);
            sleep(30000);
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

        launcherMotor = hardwareMap.get(DcMotorEx.class, "launcherMotor");
        launcherMotor.setDirection(DcMotorEx.Direction.REVERSE);
        topRightHolderServo = hardwareMap.get(Servo.class, "topRightHolderServo");
        topLeftHolderServo = hardwareMap.get(Servo.class, "topLeftHolderServo");
        leftHolderServo = hardwareMap.get(Servo.class, "leftHolderServo");
        rightHolderServo = hardwareMap.get(Servo.class, "rightHolderServo");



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