package Student;
import java.util.*;
public class PalindromeStr 
{

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
	     int n =sc.nextInt();
	       
	       int rev,rem,m;
	        m=n;
	       while(n>0)
	       {
	    	rem= n%10;
	    	rev=0;
	    	rev=rev*10+rem;
	    	n/=10;
	    	
	    	   
	       }
	       if(n==m)
	       {
	    	   System.out.println(m+"PALINDROME");
	       }
	       else
	       {
	    	   System.out.println(m+"NOT A PALINDROME");
	       }
	       
	}

}
