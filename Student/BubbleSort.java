package Student;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

	public static void main(String[] args)
	{
		 int arr[] = new int[6];
	      Scanner sc = new Scanner(System.in);
	       for(int i =0;i<arr.length;i++)
	       {
	    	   arr[i]= sc.nextInt();
	       }
	       for(int i =1;i<arr.length;i++)
	       {
	    	   for(int j=0;j<arr.length-1;j++)
	    	   {
	    		   if(arr[j]>arr[j+1])
	    		   {
	    			   int temp = arr[j];
	    			   arr[j]=arr[j+1];
	    			   arr[j+1]=temp;
	    		   }
	    		   
	    	   }
	       }
	       
             System.out.println(Arrays.toString(arr));
             sc.close();
	}

}
