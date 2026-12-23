// Name: Frederick Asante Brneya| Student ID: 22482896 | Question 3
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double normal = Math.min(hoursWorked, 160);
        double extra = Math.max(hoursWorked - 160, 0);
        return normal * hourlyRate + extra * hourlyRate * 1.5;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
