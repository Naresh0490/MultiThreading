package com.multithreading;

import java.util.Scanner;

class OneRun extends Thread
{
	@Override
	public  void run() 
	{
		Thread t = Thread.currentThread();
		String name = t.getName();
		if(name.equals("ADD"))
		{
			adding();
		}
		else if(name.equals("CHAR"))
		{
			printCharacters();
		}
		else
		{
			printingNumbers();
		}
	}
	public void adding()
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
	public void printCharacters()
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
	public void printingNumbers()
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


public class SingleRun {

	public static void main(String[] args) throws Exception
	{
		OneRun a = new OneRun();
		OneRun pc = new OneRun();
		OneRun pn = new OneRun();
		a.setName("ADD");
		pc.setName("CHAR");
		pn.setName("NUM");
		a.start();
		pc.start();
		pn.start();
		
		
	}

}
