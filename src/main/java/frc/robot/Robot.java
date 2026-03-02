package frc.robot;
import edu.wpi.first.wpilibj.TimedRobot;
public class Robot extends TimedRobot {
  public move rob = new move();
 
  @Override
  public void robotInit() 
  {

  }
  @Override
  public void teleopInit()
  {

  }
  @Override
  public void teleopPeriodic() 
  {
   rob.Move();
  }

  @Override
  public void disabledInit() 
  {
    
  }

}
