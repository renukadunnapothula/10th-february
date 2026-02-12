import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        EmployeeBuilder builder = new EmployeeBuilder();

        employees.add(
            builder.setName("Renuka")
                   .setSalary(50000)
                   .buildFullTimeEmployee()
        );

        employees.add(
            builder.setName("Rahul")
                   .setHourlyRate(500)
                   .setHoursWorked(80)
                   .buildPartTimeEmployee()
        );

        employees.add(
            builder.setName("Anita")
                   .setSalary(40000)
                   .buildContractEmployee()
        );

        PayrollService payrollService = new PayrollService();
        payrollService.generatePayrollReport(employees);
    }
}