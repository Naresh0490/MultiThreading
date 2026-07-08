package com.multithreading;
class Queue
{
	private int data;
	boolean dataIsPresent=false;
	public synchronized void setData(int data)
	{
		if(dataIsPresent==false)
		{
			this.data=data;
			System.out.println("Producer has produced value "+data);
			dataIsPresent=true;
			notify();
		}
		else
		{
			try 
			{
				wait();
			} catch (Exception e) 
			{
				
				e.printStackTrace();
			}
		}
	}
	public synchronized void getData()
	{
		if(dataIsPresent==true)
		{
			System.out.println("Consumer consumed the data "+data);
			dataIsPresent=false;
			notify();
		}
		else
		{
			try
			{
				wait();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
}
class Producer extends Thread
{
	Queue q;
	public  Producer(Queue q) 
	{
		this.q=q;
	}
	
	@Override
	public void run() 
	{
		int i=1;
		for(;;)
		{
			q.setData(i++);
		}
	}
}
class Consumer extends Thread
{
	Queue q;
	public Consumer(Queue q) 
	{
		this.q=q;
	}
	@Override
	public void run()
	{
		for(; ;)
		{
			q.getData();
		}
	}
}
public class ProducerConsumer {

	public static void main(String[] args) 
	{
		Queue q = new Queue();
		Producer p = new Producer(q);
		p.setName("Producer");
		Consumer c = new Consumer(q);
		c.setName("Consumer");
		p.start();
		c.start();

	}

}
