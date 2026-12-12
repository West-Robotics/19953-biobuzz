package org.firstinspires.ftc.teamcode.opmodes
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode
import com.qualcomm.robotcore.eventloop.opmode.TeleOp
import com.qualcomm.robotcore.hardware.CRServo
import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.Gamepad
import com.qualcomm.robotcore.hardware.Servo
import kotlin.math.abs
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain
@TeleOp(name="this14sure")
class this14sure: LinearOpMode() {
    override fun runOpMode() {
        val currentGamepad1 = Gamepad() //used to check if a button was pressed
        val currentGamepad2 = Gamepad()
        val previousGamepad1 = Gamepad()
        val previousGamepad2 = Gamepad()
        // val driveTrain = Drivetrain(hardwareMap) //pulls drivetrain subsystem
        val frontleft = hardwareMap.get("frontLeft") as DcMotorEx
        val frontright = hardwareMap.get("frontRight") as DcMotorEx
        val backleft = hardwareMap.get("backLeft") as DcMotorEx
        val backright = hardwareMap.get("backRight") as DcMotorEx
        val intake = hardwareMap.get("intake") as DcMotorEx
        val flywheel1 = hardwareMap.get("flywheel1") as DcMotor
        //val flywheel2 = hardwareMap.get("flywheel2") as DcMotor
        val servo2 = hardwareMap.get("servo2") as CRServo
        //val servo3 = hardwareMap.get("servo3") as Servo
        //val servo4 = hardwareMap.get("servo3") as Servo
        //val servo1 = hardwareMap.get("servo1") as Servo
        //servo1.position = 0.0
        //servo3.position = 0.0
        //servo4.position = 0.0
        intake.mode = DcMotor.RunMode.RUN_WITHOUT_ENCODER
        intake.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT
        intake.direction = DcMotorSimple.Direction.FORWARD
        flywheel1.mode = DcMotor.RunMode.RUN_WITHOUT_ENCODER
        flywheel1.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT
        flywheel1.direction = DcMotorSimple.Direction.REVERSE
        //flywheel2.mode = DcMotor.RunMode.RUN_WITHOUT_ENCODER
        // flywheel2.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.FLOAT
        // flywheel2.direction = DcMotorSimple.Direction.FORWARD
        servo2.direction = DcMotorSimple.Direction.REVERSE
        waitForStart()
        while (opModeIsActive()) {
         //   intake.setPower(1.0)
         //   flywheel1.setPower(1.0)
            servo2.power = 1.0
            previousGamepad1.copy(currentGamepad1) //used to check if a button was pressed
            previousGamepad2.copy(currentGamepad2)
            currentGamepad1.copy(gamepad1)
            currentGamepad2.copy(gamepad2)

            frontright.setDirection(DcMotorSimple.Direction.REVERSE)
            backright.setDirection(DcMotorSimple.Direction.REVERSE)


            // Drive: left stick = strafe/forward, right stick x = turn
            val x = gamepad1.left_stick_x.toDouble() // driving controls
            val y = -gamepad1.left_stick_y.toDouble() * 1.1 // *1.1 counteracts imperfect strafing stick is inverted (up = negative)
            val turn = gamepad1.right_stick_x.toDouble()

            var denominator = maxOf(abs(x), abs(y), abs(turn), 1.0)

            frontleft.setPower((y + x + turn) / denominator)
            backleft.setPower((y - x + turn) / denominator)
            frontright.setPower((y - x - turn) / denominator)
            backright.setPower((y + x - turn) / denominator)


            if(currentGamepad1.left_trigger > 0 && !(previousGamepad1.left_trigger > 0)) {
                intake.power = 1.0
            }else if(gamepad1.aWasPressed()) {
                intake.power = -0.5

            }else{
               // intake.power = 0.0
            }




            }
            if(gamepad1.rightBumperWasPressed()){
                flywheel1.power = 1.0
                // flywheel2.power = 1.0
            }else{
                //flywheel1.power = 0.0
                // flywheel2.power = 0.0
            }


            if (currentGamepad1.leftBumperWasPressed()) {
                servo2.power = 1.0
            }else{
                //servo2.power = 0.0
            }

//            if(gamepad1.rightBumperWasPressed()) {
//                servo1.position = 0.4
//            }else{
//                servo1.position = 0.25
//            }
        }
    }