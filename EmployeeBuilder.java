public class EmployeeBuilder {

    private String name;
    private double salary;
    private double hourlyRate;
    private int hoursWorked;

    public EmployeeBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public EmployeeBuilder setSalary(double salary) {
        this.salary = salary;
        return this;
    }

    public EmployeeBuilder setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
        return this;
    }

    public EmployeeBuilder setHoursWorked(int hoursWorked) {
        this.hoursWorked = hoursWorked;
        return this;
    }

    public Employee buildFullTimeEmployee() {
        return new FullTimeEmployee(name, salary);
    }

    public Employee buildPartTimeEmployee() {
        return new PartTimeEmployee(name, hourlyRate, hoursWorked);
    }

    public Employee buildContractEmployee() {
        return new ContractEmployee(name, salary);
    }
}
