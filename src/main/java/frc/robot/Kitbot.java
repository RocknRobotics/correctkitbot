package frc.robot;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;
public class Kitbot {
    private SparkMax myMotorLeftFront, myMotorLeftBack, myMotorRightFront, myMotorRightBack;
    private TalonSRX myMotorShoot,myMotorShot;
    private double acceleration = 0.25; 
    public Kitbot() {
        myMotorLeftFront = new SparkMax(frc.robot.Constants.id1,MotorType.kBrushless);
        myMotorLeftBack = new SparkMax(frc.robot.Constants.id2,MotorType.kBrushless);
        myMotorRightFront = new SparkMax(frc.robot.Constants.id3,MotorType.kBrushless);
        myMotorRightBack = new SparkMax(frc.robot.Constants.id4,MotorType.kBrushless);
        myMotorShoot = new TalonSRX(frc.robot.Constants.id5);
        myMotorShot = new TalonSRX(frc.robot.Constants.id6);
        
        updateRampRate();
    }

    private void updateRampRate() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.openLoopRampRate(acceleration); 
        config.closedLoopRampRate(acceleration);
        myMotorLeftFront.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        myMotorLeftBack.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        myMotorRightFront.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        myMotorRightBack.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        myMotorShoot.configOpenloopRamp(acceleration);
        myMotorShot.configOpenloopRamp(acceleration);
    }

    public void leftForward(double percent) {
        myMotorLeftFront.set( percent);
        myMotorLeftBack.set( percent);
    }

    public void rightForward(double percent) {
        myMotorRightFront.set(percent);
        myMotorRightBack.set(percent);
    }

    public double increase() {
        if (acceleration < 1.0) {
            acceleration += 0.05;
            updateRampRate();
        }
        return acceleration;
    }

    public double decrease() {
        if (acceleration > 0.0) {
            acceleration -= 0.05;
            updateRampRate();
        }
        return acceleration;
    }
    public void shoot(double speed)
    {
        myMotorShoot.set(TalonSRXControlMode.PercentOutput, speed);
    }
    public void pickup(double speed)
    {
        myMotorShot.set(TalonSRXControlMode.PercentOutput, speed);
    }
    public void estop() {
        leftForward(0);
        rightForward(0);
    }
}