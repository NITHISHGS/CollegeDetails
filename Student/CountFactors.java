package Student;

import java.util.Scanner;

public class CountFactors {

	public static void main(String[] args)
	{
	  	Scanner A1 = new Scanner(System.in);
		int a;
		int count = 0;
		System.out.println("ENTER A");
		a=A1.nextInt();
		for(int i =1;i<=a;i++)
		{
			  if(a%i==0)
		    	{
				  System.out.println(i);
			    	count++;
		     	}
		     	System.out.println(count);
	               	}
		 if(count==2)
		{
			System.out.println("prime");
		}
		if(count>2)
		{
			System.out.println("composite");
		}
		if(count<2)
		{
			System.out.println("neithier prime nor composite");
		}

            	}
	

   }
