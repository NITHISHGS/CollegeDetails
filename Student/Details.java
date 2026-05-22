package Student;

import java.util.Scanner;

public class Details {

    void data() {

        Scanner a = new Scanner(System.in);

        String clgName = "KNCET";

        // Loop for 10 persons
        for (int i = 1; i <= 10; i++) {

            System.out.println("\nENTER DETAILS OF STUDENT " + i);

            // Variables    
            String name;
            int rollNo;
            String contactNo;
            double marks;

            // Input
            System.out.println("ENTER NAME");
            name = a.nextLine();

            System.out.println("ENTER ROLL NO");
            rollNo = a.nextInt();

            System.out.println("ENTER CONTACT NUMBER");
            contactNo = a.next();

            System.out.println("ENTER MARKS");
            marks = a.nextDouble();

            a.nextLine(); // clears buffer

            // Output
            System.out.println("\n----- STUDENT DETAILS -----");
            System.out.println("Name        : " + name);
            System.out.println("Roll No     : " + rollNo);
            System.out.println("Contact No  : " + contactNo);
            System.out.println("Marks       : " + marks);
            System.out.println("College Name: " + clgName);
        }

        a.close();
    }

    public static void main(String[] args) {

        Details ob = new Details();
        ob.data();
    }
}