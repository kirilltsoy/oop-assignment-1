package university;

public class Course {
    private String title;
    private int credits;
    private int maxStudents;
    private int enrolledStudents;

    public Course() {
        this.title = "Untitled Course";
        this.credits = 3;
        this.maxStudents = 30;
        this.enrolledStudents = 0;
    }

    public Course(String title, int credits, int maxStudents, int enrolledStudents) {
        this.title = title;
        setCredits(credits);
        setMaxStudents(maxStudents);
        setEnrolledStudents(enrolledStudents);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits > 0) {
            this.credits = credits;
        } else {
            System.out.println("Credits must be positive!");
        }
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    public void setMaxStudents(int maxStudents) {
        if (maxStudents > 0) {
            this.maxStudents = maxStudents;
        } else {
            System.out.println("Max students must be positive!");
        }
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(int enrolledStudents) {
        if (enrolledStudents >= 0 && enrolledStudents <= this.maxStudents) {
            this.enrolledStudents = enrolledStudents;
        } else {
            System.out.println("Invalid number of enrolled students!");
        }
    }

    public boolean hasAvailableSeats() {
        return enrolledStudents < maxStudents;
    }

    public void enrollOneStudent() {
        if (hasAvailableSeats()) {
            this.enrolledStudents++;
            System.out.println("1 student enrolled in " + title + ".");
        } else {
            System.out.println("Course " + title + " is full!");
        }
    }
}