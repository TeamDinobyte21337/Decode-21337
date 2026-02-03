package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "Motor", group = "LinearOpMode")
public class Motor extends LinearOpMode{

    DcMotorEx Motor;

    public void runOpMode(){
        waitForStart();

        // hardware mapping (make sure the robot can read them, recognize the existence of the hardware)

        // motor mapping

        while(opModeIsActive()) {

            Motor = hardwareMap.get(DcMotorEx.class, "Motor");
            Motor.setDirection(DcMotorEx.Direction.REVERSE);


            double forward = 0.8*gamepad1.right_trigger;  // range: 0 to 1
            double reverse = 0.8*gamepad1.left_trigger;

            double power = forward - reverse;

            Motor.setPower(power);

        }

        }
    }

