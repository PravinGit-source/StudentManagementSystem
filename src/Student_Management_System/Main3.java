package Student_Management_System;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main3 {
	private static List<Student> studentList;
    public static void main(String[] args) {
System.out.println("*********Student Management System*********");
System.out.println("*********Welocme*********");
 studentList = new ArrayList<Student>();
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter the Name");
    String name = sc.next();
    System.out.println("You have entered the name "+name);
    System.out.println("Enter the Age");
    int age = sc.nextInt();
    System.out.println("The Student's age is "+age);
    
        
}

}
