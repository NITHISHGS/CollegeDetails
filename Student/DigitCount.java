package Student;

import java.util.Scanner;

public class DigitCount {

	public static void main(String[] args) 
	{
		int a,count;
		Scanner A = new Scanner(System.in);
		count = 0; int sum= 0;
		int diff = 0;
		
		System.out.print("ENTER A");
		a =A.nextInt();
		while(a>0)
		{
		  
			int b = a%10;
			  a/=10;
			count++;
			sum= sum+b;
			diff=b- a;
			
		
		}
		
		System.out.println(count);
		System.out.println(sum);
		System.out.println(diff);

	}

}
