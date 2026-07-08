package com.multithreading;
class Captain extends Thread
{
	@Override
	public void run() 
	{
		try
		{
			BattingCoach ba = new BattingCoach();
			BowlingCoach bo = new BowlingCoach();
			ba.setName("BAT");
			bo.setName("BOWL");
			ba.setDaemon(true);
			bo.setDaemon(true);
			ba.start();
			bo.start();
			System.out.println(getName() +" has entered into the ground");
			sleep(5000);
			System.out.println(getName()+" will do warm-up");
			sleep(5000);
			System.out.println(getName()+" will do fielding practicising");
			sleep(5000);
			System.out.println(getName()+" will do batting practicing");
			sleep(5000);
			System.out.println(getName()+" will do bowling practicing");
			sleep(5000);
			System.out.println(getName()+" will go to hotel");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
class BattingCoach extends Thread
{
	@Override
	public void run() 
	{
		for(; ;)
		{
			System.out.println(getName()+" is int the ground");
			try {
				sleep(5000);
			} catch (Exception e) 
			{

				e.printStackTrace();
			}
		}
	}
}
class BowlingCoach extends Thread
{
	@Override
	public void run() 
	{
		for(; ;)
		{
			System.out.println(getName()+" is int the ground");
			try {
				sleep(5000);
			} catch (Exception e) 
			{

				e.printStackTrace();
			}
		}
	}
}
public class DaemonThread {

	public static void main(String[] args) 
	{
		Captain c = new Captain();
		c.setName("CAP");
		c.start();



	}

}
