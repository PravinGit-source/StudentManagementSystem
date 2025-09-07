package Student_Management_System;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


public class Main2 {
	private static List<Student> studentList;
    public static void main(String[] args) {

 studentList = new ArrayList<Student>();
    	
        // Student 1
        Student s1 = new Student("Pravin", 30, "1");
        s1.enrollCourse("Java");
        s1.enrollCourse("C#");
        s1.enrollCourse("DSA");
        s1.printStudentInfo(); // <<< print after enrollment

        // Student 2
        Student s2 = new Student("Aman", 20, "2");
        s2.enrollCourse("Java");
        s2.printStudentInfo(); // <<< add this if you want Aman’s info too
        // System.out.println(s2); // optional
        
        Student s3 = new Student("Ramu", 25, "3");
        s3.enrollCourse("DSA");
        s3.printStudentInfo();
        
        Student s4 = new Student("Adi", 25, "4");
        s4.enrollCourse("DSA");
        s4.printStudentInfo();
        
        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        
        Student result = findStudentById("3");
        System.out.println("Result:- "+ result);
        sortByName();
    }
public static void sortByName() {
	
	Comparator <Student> studentnamecomparator = (o1,o2) -> (o1.getName().compareTo(o2.getName()));
	Collections.sort(studentList,studentnamecomparator);
	System.out.println(studentList);
	
//		Comparator <Student> studentnamecomparator = new Comparator<Student>()
//				{
//			@Override
//			public int compare(Student o1, Student o2) {
//				// TODO Auto-generated method stub
//				return o1.getName().compareTo(o2.getName());
//			}
//				};
//				
//				Collections.sort(studentList,studentnamecomparator);
//				System.out.println(studentList);
	}

public static Student findStudentById(String studentId)
{
	Student result = null;
	
	try {
	result = studentList.stream().filter(x -> x.getStudent_Id().equalsIgnoreCase(studentId)).findFirst().orElseThrow(()-> new RuntimeException("No data found"));
	
	}
	catch(Exception e)
	{
		System.err.println("Student with Id "+studentId+" is not found");
	}
	return result;
}

}
