package university;

public class Student {
    private String name;
    private int age;
    private double gpa;
    private boolean enrolled;
    private static int studentCount = 0;

    public Student() {
    this.name = "Unknown";
    this.age = 18;
    this.gpa = 0.0;
    this.enrolled = true;
    studentCount++;
    }

    public Student(String name, int age, double gpa, boolean enrolled) {
    this.name = name;
    this.age = age;
    this.gpa = gpa;
    this.enrolled = enrolled;
    studentCount++;
    }


    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 15 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age! Keeping previous value.");
        }
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA (must be 0.0 - 4.0)! Keeping previous value.");
        }
    }

    public boolean isEnrolled() {
        return enrolled;
    }

    public void setEnrolled(boolean enrolled) {
        this.enrolled = enrolled;
    }

    public String getAcademicStatus() {
        if (!enrolled) {
            return "Expelled / Inactive";
        } else if (gpa >= 3.5) {
            return "Dean's List";
        } else if (gpa >= 2.0) {
            return "Good Standing";
        } else {
            return "Academic Probation";
        }
    }

    public void updateGpa(double delta) {
        double newGpa = this.gpa + delta;
        if (newGpa > 4.0) {
            this.gpa = 4.0;
        } else if (newGpa < 0.0) {
            this.gpa = 0.0;
        } else {
            this.gpa = newGpa;
        }
    }

    public static int getStudentCount() {
        return studentCount;
    }
}

