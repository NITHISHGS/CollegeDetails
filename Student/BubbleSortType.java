package Student;

import java.util.Scanner;

public class BubbleSortType
{
	      
	void unique()
	{
		int arr[] = new int[6];
	
	
	
	
	 
			if(arr[0]!=arr[1])
			{
				System.out.println(arr[0]);
			}
			 for(int i =1;i<arr.length-1;i++)
			 {
				 if(arr[i]!=arr[i-1] && arr[i]!=arr[i+1])
		        {
		        	System.out.println(arr[i]);
		        								
		        }
	 }
		
	 }
	void distint()
	{
		
	}
	

	       
	public static void main(String[] args)
	
	{
			 Scanner sc = new Scanner(System.in);
			 int arr[] = new int[6];
		      for(int i =0;i<arr.length;i++)
		      {
		   	     arr[i]= sc.nextInt();
		      }
	}
		BubbleSortType ob = new BubbleSortType();
		ob.unique();
	}
