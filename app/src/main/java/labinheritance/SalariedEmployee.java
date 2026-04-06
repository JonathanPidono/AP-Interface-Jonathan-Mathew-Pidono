package labinheritance;

public class SalariedEmployee extends Employee {
    private double weeklySalary;

    public SalariedEmployee(String name, String employeeId, double salary) {
        super(name, employeeId);
        this.weeklySalary = salary;
    }

    @Override
    public double getPaymentAmount() {
        return weeklySalary;
    }
}