package com.multithreading;
class Warrior extends Thread
{
	String res1 = "Brahmastra";
	String res2 = "Sarpastra";
	String res3 = "Pashupatastra";
	
	@Override
	public void run() 
	{
		String name = getName();
		if(name.equals("ARJUNA"))
		{
			arjuna();
		}
		else
		{
			karna();
		}
			
	}
	public void arjuna()
	{
		try
		{
			sleep(5000);
			synchronized(res1)
			{
				System.out.println("Arjun acquired " + res1);
				sleep(5000);
				synchronized(res2)
				{
					System.out.println("Arjuna acquired " + res2);
					sleep(5000);
					synchronized(res3)
					{
						System.out.println("Arjuna acquired " + res3);
					}
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public void karna()
	{
		try
		{
			sleep(5000);
			synchronized(res3)
			{
				System.out.println("Karna acquired " + res3);
				sleep(5000);
				synchronized(res2)
				{
					System.out.println("Karna acquired " + res2);
					sleep(5000);
					synchronized(res1)
					{
						System.out.println("Karna acquired " + res1);
					}
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}


public class SynchronizedBlock {

	public static void main(String[] args)
	{
		
		Warrior w1 = new Warrior();
		Warrior w2 = new Warrior();
		w1.setName("ARJUNA");
		w2.setName("KARNA");
		w1.start();
		w2.start();
	}

}
