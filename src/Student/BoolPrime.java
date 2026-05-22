package Student;

import java.util.Scanner;

public class BoolPrime
    	{
            	public static void main(String[]args)
				{
					
						Scanner B = new Scanner(System.in);
						System.out.println("ENTER X");
						int x = B.nextInt();
						System.out.println("ENTER X1");
						int x1 = B.nextInt();
						for(int i =x; i<=x1;i++)
						{
						   boolean flag = true;
							for(int j =2;j<=i/2;j++)
							{
								if(i%j==0)
								{
								flag = false;
								break;
								}
							
						
									}
							if(flag)
							{
								System.out.println(i);
								}
							B.close();
							
		}
	}

	}
    	
