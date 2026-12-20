package university;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Student s1 = new Student("Kirill", 17, 3.6, true);
        Student s2 = new Student();

        Course c1 = new Course("Object-Oriented Programming", 5, 30, 29);
        Professor p1 = new Professor("Dr. Smith", "Software Engineering", 500000.0, 10);

        System.out.println("--- Create a new Student ---");
        System.out.print("Enter name: ");
        String inputName = scanner.nextLine();
        System.out.print("Enter age: ");
        int inputAge = scanner.nextInt();
        System.out.print("Enter GPA (0.0 - 4.0): ");
        double inputGpa = scanner.nextDouble();
        System.out.print("Is enrolled (true/false): ");
        boolean inputEnrolled = scanner.nextBoolean();

        Student s3 = new Student(inputName, inputAge, inputGpa, inputEnrolled);

        System.out.println("\n--- Student s2 BEFORE modification ---");
        System.out.println("Name: " + s2.getName() + ", Age: " + s2.getAge() + ", GPA: " + s2.getGpa() + ", Status: " + s2.getAcademicStatus());

        s2.setName("Yerassyl");
        s2.setAge(18);
        s2.setGpa(3.2);
        s2.setEnrolled(true);

        System.out.println("--- Student s2 AFTER modification ---");
        System.out.println("Name: " + s2.getName() + ", Age: " + s2.getAge() + ", GPA: " + s2.getGpa() + ", Status: " + s2.getAcademicStatus());

        System.out.println("\n--- Methods Demonstration ---");
        System.out.println(s1.getName() + " GPA before update: " + s1.getGpa());
        s1.updateGpa(0.2);
        System.out.println(s1.getName() + " GPA after update: " + s1.getGpa() + " (" + s1.getAcademicStatus() + ")");

        System.out.println("Course '" + c1.getTitle() + "' has seats? " + c1.hasAvailableSeats());
        c1.enrollOneStudent();
        System.out.println("Course '" + c1.getTitle() + "' enrolled: " + c1.getEnrolledStudents() + "/" + c1.getMaxStudents());
        c1.enrollOneStudent();

        System.out.println("Professor " + p1.getName() + " annual salary before raise: " + p1.calculateAnnualSalary());
        p1.giveRaise(10);
        System.out.println("Professor " + p1.getName() + " annual salary after 10% raise: " + p1.calculateAnnualSalary());

        Student[] students = {s1, s2, s3};
        System.out.println("\n--- All Students List ---");
        for (int i = 0; i < students.length; i++) {
            Student st = students[i];
            System.out.println((i + 1) + ". " + st.getName() + " | Age: " + st.getAge() + " | GPA: " + st.getGpa() + " | Status: " + st.getAcademicStatus());
        }

        System.out.println("\nTotal Student objects created: " + Student.getStudentCount());

        scanner.close();
    }
}