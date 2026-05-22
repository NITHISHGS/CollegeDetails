package Student;
import java.util.*;

public class Array {

	public static void main(String[] args) 
	{
       int arr[] = new int[6];
       int sum=0;
      Scanner sc = new Scanner(System.in);
       for(int i =0;i<arr.length;i++)
       {
    	   arr[i]= sc.nextInt();
       }
       for(int i=arr.length-1;i>=0;i--)
       {
    	   if(i%2==0)
    	   {
    		   System.out.println(i+" : "+arr[i]);
    	   }
       }
       for(int i=0; i<=arr.length-1;i++)
       {
    	  
    	   sum=sum+arr[i];
    	   if(i%2==0)
    	   {
    		   System.out.println(i+" : "+arr[i]);
    	   }
       }
       System.out.println("sum"+sum);
       sc.close();
       

	}

}
