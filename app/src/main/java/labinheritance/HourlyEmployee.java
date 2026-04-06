package labinheritance;

public class HourlyEmployee extends Employee {
    private double hourlySalary;
    private int hoursWorked;

    public HourlyEmployee(String name, String employeeId, double salary, int hoursWorked){
        super(name, employeeId);
        this.hourlySalary = salary;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double getPaymentAmount() {
        return hourlySalary * hoursWorked;
    }
}
