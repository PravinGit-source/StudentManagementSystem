package Student_Management_System;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Main4 {
	private static Scanner sc;
	private static List<Student> studentList;
    public static void main(String[] args) {
System.out.println("*********Student Management System*********");

 studentList = new ArrayList<Student>();
 sc = new Scanner(System.in);
 while(true)
 {
	 System.out.println("*********Welocme*********");
    System.out.println("Select an Option....");
    System.out.println("1. Regester a Student");
    System.out.println("2. Find Student with Student ID");
    System.out.println("3. List all student Information");
    System.out.println("4. List student Information in Sorted Order");
    System.out.println("5. Exit");
    int options = sc.nextInt();
    switch(options)
    {
    case 1: enrollStudent(sc);
    break;
    
    case 2: findStudentByID(sc);
    break;
    
    case 3:PrintAllStudentsData(sc);
    break;
    
    case 4:sortByName();
    break;
    
    case 5:Exit();
    
    default: System.out.println("Invalid Option Selected.....Enter between 1 to 5");
    
    }
 }  
    
}
    

	private static void sortByName() {
		// TODO Auto-generated method stub
	    if (studentList.size() > 0) {
	        System.out.println("Sorting students by name...");
	        studentList.sort((s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));
	        for (Student s : studentList) {
	            s.printStudentInfo();
	        }
	    } else {
	        System.err.println("Student list is empty. Nothing to sort.");
	    }
	}
	private static void Exit() {
		// TODO Auto-generated method stub
		System.out.println("Good Bye");
		System.exit(0);
	}
	private static void PrintAllStudentsData(Scanner sc2) {
		// TODO Auto-generated method stub
		if(studentList.size()>0)
    	{
    	System.out.println("Printing All Student Data");
    	for (Student s: studentList)
    	{
    		s.printStudentInfo();
    	}
    	}
    	else
    	{
    		System.err.println("Student List is empty and No Record Found");
    	}
	}
	private static void findStudentByID(Scanner sc2) {
		// TODO Auto-generated method stub
		Student result = null;
		System.out.println("Enter the Student ID");
		String studentId = sc2.next();
		try {
			result = studentList.stream().filter(x -> x.getStudent_Id().equalsIgnoreCase(studentId)).findFirst().orElseThrow(()-> new RuntimeException("No data found"));
		
		}
		catch(Exception e)
		{
			System.err.println("Student with Id "+studentId+" is not found");
		}
		result.printStudentInfo();
		
	}
	private static void enrollStudent(Scanner sc2) {
		// TODO Auto-generated method stub
		System.out.println("Enter Student Name");
		String studentname = sc2.next();
		
		System.out.println("Enter Student Age");
		int studentage = sc2.nextInt();
		
		System.out.println("Enter Student ID");
		String studentId = sc2.next();
		
		Student newStudent = new Student(studentname,studentage,studentId);
		studentList.add(newStudent);

		while(true)
		{
		System.out.println("Enter the Course to be Enrolled.....! Type done to exit");
		String courseName = sc2.next();
		if (courseName.equalsIgnoreCase("done"))
		{
			break;
		}
		newStudent.enrollCourse(courseName);
		}
		
		newStudent.printStudentInfo();
		
		
		
	}

}
