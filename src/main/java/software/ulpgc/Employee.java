package software.ulpgc;

public class Employee {
    private String name;
    private final int hoursWorked;
    private final double salaryPerHour;

    public Employee(String name, double salaryPerHour, int hoursWorked) {
        this.salaryPerHour = salaryPerHour;
        this.hoursWorked = hoursWorked;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double getSalaryPerHour() {
        return salaryPerHour;
    }

    public double getSalary() {
        return salaryPerHour * hoursWorked;
    }
}
