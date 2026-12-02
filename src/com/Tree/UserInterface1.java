package com.Tree;

import java.util.Scanner;

public class UserInterface1 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		NumAvg obj = new NumAvg();
		
		int choice;
		
		do
		{
			System.out.println("1.Add number");
			System.out.println("2.Find average");
			System.out.println("3.Exit");
			
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			
			switch (choice) 
			{
			case 1:
				System.out.println("Enter the number");
				int num = sc.nextInt();
				
				obj.addNum(num);
				break;
			
			case 2:
				if(obj.getNumSet().isEmpty())
				{
					System.out.println("The set is empty");
				}
				else
				{
					System.out.println(obj.calAvg());
				}
				break;
				
			case 3:
				System.out.println("Thank you for using application");
				break;
				
			default:
				System.out.println("Invalid choice");
			
			}
	}while(choice != 3);

	
}


}

