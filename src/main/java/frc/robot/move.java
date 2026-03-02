package frc.robot;
import edu.wpi.first.wpilibj.PS4Controller;

public  class move 
{
  private Kitbot rob = new Kitbot();
  private PS4Controller p4 = new PS4Controller(frc.robot.Constants.ports);
  private double y1 = 0;    
  private double x1 = 0; 
  private double aceleration=.25;
  public void Move()
  {
    x1=0;
    y1=0;
    y1= p4.getLeftY();  
    x1= p4.getRightX(); 
    if(Math.abs(y1)<frc.robot.Constants.deadzone1)
    {
     y1=0;
    }
    if(Math.abs(x1)<frc.robot.Constants.deadzone2)
    {
     x1=0;
    }
    if(Math.abs(y1)>Math.abs(x1))
    {
    rob.rightForward(y1);
    rob.leftForward(y1);
    System.out.println("YVelocity: "+y1);
    }
    if(x1==0&&y1==0)
    {
      rob.leftForward(0);
      rob.rightForward(0);
    }
    if(Math.abs(x1)>Math.abs(y1))
    {
    rob.rightForward(x1);
    System.out.println("XVelocity: "+x1);
    x1=x1*-1;
    rob.leftForward(x1);
    }
    y1=0;
    x1=0;
   if(p4.getR2ButtonPressed()==true)
   {
    aceleration=rob.decrease();
   }
   if(p4.getL2ButtonPressed()==true)
   {
    aceleration=rob.increase();
   }
   if(p4.getL1ButtonPressed()==true)
   {
    rob.estop();
   }
   if(p4.getCircleButtonPressed())
   {
    rob.shoot(1);
   }
   if(p4.getCircleButtonPressed())
   {
    rob.pickup(1);
   }
   System.out.println("Aceleration: "+aceleration);
  }
}