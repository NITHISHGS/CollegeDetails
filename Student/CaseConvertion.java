package Student;
import java.util.Scanner;
public class CaseConvertion {

	public static void main(String[] args)
	{ 
		System.out.println("ENTER CHARECTOR");
		Scanner A = new Scanner(System.in);
				char x=A.next().charAt(0);
		System.out.println( (char)(x+32));
	

	}

}
