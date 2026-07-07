package com.multithreading;
class Bathroom
{
	public synchronized void use()
	{
		try
		{
			Thread t = Thread.currentThread();
			String name = t.getName();
			System.out.println(name+" is entered the Bathroom");
			Thread.sleep(5000);
			System.out.println(name+" is using Bathroom");
			Thread.sleep(5000);
			System.out.println(name+" is exited from Bathroom");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}
}
class Boy extends Thread
{
	Bathroom ba;
	public Boy(Bathroom ba)
	{
		this.ba=ba;
	}
	@Override
	public void run() 
	{
		ba.use();
	}
}
class Girl extends Thread
{
	Bathroom ba;
	public Girl(Bathroom ba)
	{
		this.ba=ba;
	}
	@Override
	public void run() 
	{
		ba.use();
	}
}
class Others extends Thread
{
	Bathroom ba;
	public Others(Bathroom ba)
	{
		this.ba=ba;
	}
	@Override
	public void run() 
	{
		ba.use();
	}
}

public class Synchronization 
{

	public static void main(String[] args) 
	{
		Bathroom ba = new Bathroom();
		Boy b = new Boy(ba);
		Girl g = new Girl(ba);
		Others o = new Others(ba);
		b.setName("BOY");
		g.setName("GIRL");
		o.setName("OTHERS");
		b.start();
		g.start();
		o.start();

	}

}
