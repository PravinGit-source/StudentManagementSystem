package Student_Management_System;

public class Main {
    public static void main(String[] args) {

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
    }


}
