
package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@Autonomous(name = "FarRed")
public class FarRed extends LinearOpMode {
    DcMotor fR;
    DcMotor fL;
    DcMotor rR;
    DcMotor rL;


    @Override
    public void runOpMode() throws InterruptedException {
        fR = hardwareMap.get(DcMotorEx.class,"rightFrontMotor");
        fL = hardwareMap.get(DcMotorEx.class,"leftFrontMotor");
        rR = hardwareMap.get(DcMotorEx.class,"rightBackMotor");
        rL = hardwareMap.get(DcMotorEx.class,"leftBackMotor");

        //if (isStopRequested()) return;
        waitForStart();
        while (opModeIsActive()) {
            straight(1500,0.5);
            sleep(1000);
            strafe(-500, 0.5);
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