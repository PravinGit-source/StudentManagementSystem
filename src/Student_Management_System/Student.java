package Student_Management_System;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String Student_Id;
	private List<String> courses;
	
	public Student(String name, int age, String student_Id) {
		super();
		if(ValidateAge(age) && ValidateName(name) && ValidateStudentId(student_Id))
		{
		this.name = name;
		this.age = age;
		Student_Id = student_Id;
		courses = new ArrayList<String>();
		}
	}
	
	public void enrollCourse(String course)
	{
		if(ValidateCourse(course)) {
		if (!courses.contains(course))		
		{
			courses.add(course);
			System.out.println(name+" is enrolled to "+course+" course successfully");
		}
		else
		{
			System.out.println("Student is already enrolled to the course"+course);
		}
		}
	}

	public void printStudentInfo()
	{
		System.out.println("===========Student Information========");
		System.out.println("Student Name "+name);
		System.out.println("Student Age "+age);
		System.out.println("Student ID "+Student_Id);
		System.out.println("Student Courses "+courses);
		
		
	}
	
	@Override
	public String toString() {
		return "Student Details [name=" + name + ", age=" + age + ", Student_Id=" + Student_Id + ", courses=" + courses + "]";
	}
	
	public boolean ValidateAge(int age)
	{
		if (age>=17 && age<40)
		{
			return true;
		}
		else
		{
			System.err.println("Student age is not valid it should be between 18 to 40");
			return false;
		}
	}
	
	public boolean ValidateName (String name)
	{
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher=namePattern.matcher(name);
		if (nameMatcher.matches())
		{
			return true;
		}
		else
		{
			System.err.println("Invalid student name:- Enter name only with alphabets");
			return false;
		}
	}
	
	public boolean ValidateStudentId (String Student_Id)
	{
		String StudentIdRegex = "^[0-9]+$";
		Pattern StudentIdPattern = Pattern.compile(StudentIdRegex);
		Matcher StudentIdMatcher = StudentIdPattern.matcher(Student_Id);
		if (StudentIdMatcher.matches())
		{
			return true;
		}
		else
		{
			System.err.println("Invalid Student ID:- Enter ID only with numbers");
			return false;
		}
	}
	
	public boolean ValidateCourse(String course)
	{
		if ((course.equalsIgnoreCase("Java")) || (course.equalsIgnoreCase("C#")) || (course.equals("DSA")))
		{
			return true;
		}
		else
		{
			System.err.println("Invalid Course name:- Enter course name only from given list [Java, C#, DSA]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudent_Id() {
		return Student_Id;
	}

	public List<String> getCourses() {
		return courses;
	}
	
	
	
}
