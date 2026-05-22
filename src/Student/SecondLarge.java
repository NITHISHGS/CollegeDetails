package Student;

import java.util.Scanner;

public class SecondLarge {

	public static void main(String[] args)
	{
		Scanner A = new Scanner(System.in);
		int a,b,c;
		System.out.println("ENTER A");
		a=A.nextInt();
		System.out.println("ENTER B");
	 	b=A.nextInt();
	 	System.out.println("ENTER C");
		c=A.nextInt();
			if(a>b&&a<c)
			{
				System.out.println(a+"A IS 2ND LARGEST"+a);
			}
			else if(b<c)
			{
				System.out.println(b+"B IS 2ND LARGEST");
			}
			else
			{
				System.out.println(c+"C IS 2ND LARGEST");
			}
			}

	}


