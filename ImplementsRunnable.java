package com.multithreading;

import java.util.Scanner;

class Demo11 implements Runnable
{
	@Override
	public void run()
	{
		System.out.println("Adding is started");
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number1");
		int a = scan.nextInt();
		System.out.println("Enter the number2");
		int b = scan.nextInt();
		int c =a+b;
		System.out.println(c);
		System.out.println("Adding is completed");
	}
	
}
class Demo22 implements Runnable
{
	@Override
	public void run()
	{
		System.out.println("Printing characters is started");
		for(int i=65;i<=69;i++)
		{
			System.out.println((char)(i));
			try {
				Thread.sleep(3000);
			} catch (Exception e) 
			{
				e.printStackTrace();
			}
		}
		System.out.println("Printing characters is completed");
	}
}
class Demo33 implements Runnable
{
	@Override
	public void run()
	{
		System.out.println("Printing Numbers is started");
		for(int i=1;i<=5;i++)
		{
			System.out.println(i);
			try {
				Thread.sleep(3000);
			} catch (Exception e) 
			{
				e.printStackTrace();
			}
		}
		System.out.println("Printing Numbers is completed");
	}
}

public class ImplementsRunnable {

	public static void main(String[] args) 
	{
		Demo11 d1 = new Demo11();
		Demo22 d2 = new Demo22();
		Demo33 d3 = new Demo33();
		Thread t1 = new Thread(d1);
		Thread t2 = new Thread(d2);
		Thread t3 = new Thread(d3);
		t1.start();
		t2.start();
		t3.start();
		
				
	}

}
