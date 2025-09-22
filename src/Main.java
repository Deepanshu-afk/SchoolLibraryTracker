import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Neha", Arrays.asList("Maths", "Science")));
        students.add(new Student(102, "Anil", Arrays.asList("English")));
        students.add(new Student(103, "Rahul", Arrays.asList()));
        students.add(new Student(104, "Ria", Arrays.asList("Maths")));
        students.add(new Student(105, "Sara", Arrays.asList("History", "Science")));

        System.out.println("Student Name & Borrowed Book Count:");
        for (Student s : students) {
            System.out.println(s.getName() + " has " + s.getBorrowedBooks().size() + " book.");
        }


    }
}