package university;

public class Professor {
    private String name;
    private String department;
    private double salary;
    private int yearsOfExperience;

    public Professor() {
        this.name = "TBA";
        this.department = "General";
        this.salary = 300000.0;
        this.yearsOfExperience = 0;
    }

    public Professor(String name, String department, double salary, int yearsOfExperience) {
        this.name = name;
        this.department = department;
        setSalary(salary);
        setYearsOfExperience(yearsOfExperience);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative!");
        }
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        } else {
            System.out.println("Experience cannot be negative!");
        }
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void giveRaise(double percentage) {
        if (percentage > 0) {
            this.salary += this.salary * (percentage / 100.0);
        }
    }
}