package Student;

import java.util.Scanner;

public class RelationalArray {

	public static void main(String[] args)
	{
		 int arr[] = new int[4];
	      Scanner sc = new Scanner(System.in);
	    
	       for(int i =0;i<arr.length-1;i++)
	       {
	    	   
	    	   arr[i]= sc.nextInt();
	       }
	       for(int i =0;i<arr.length-1;i++)
	       {
	    	  
	    	   if(arr[i]>arr[i+1])
	    	   {
	    		   System.out.println(i+":"+arr[i]+" IS GREATEST");
	    	   }
	    	   else if(arr[i]<arr[i+1])
	    	   {
	    		   System.out.println(i+":"+arr[i]+" IS LOWEST");
	    	   }
	    	   else
	    	   {
	    		   System.out.println(i+":"+arr[i]+" IS MIDDLE ELEMENT");
	    	   }
	    	 
	    	 
	       }
	       

	}

}
