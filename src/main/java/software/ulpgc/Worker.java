package software.ulpgc;

public class Worker {
    final private String fullName;
    final private double hourlyRate;
    private int workedHours;

    public Worker(int workedHours, double hourlyRate, String fullName) {
        this.workedHours = workedHours;
        this.hourlyRate = hourlyRate;
        this.fullName = fullName;
    }

    public int getWorkedHours() {
        return workedHours;
    }

    public void setWorkedHours(int workedHours) {
        this.workedHours = workedHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public String getFullName() {
        return fullName;
    }

    public int getSalary() {
        return (int) (workedHours * hourlyRate);
    }
}
