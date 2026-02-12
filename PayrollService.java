import java.util.List;

public class PayrollService {

    public void generatePayrollReport(List<Employee> employees) {
        System.out.println("---- Payroll Report ----");

        for (Employee emp : employees) {
            System.out.println(
                "Employee: " + emp.getName() +
                " | Salary: ₹" + emp.calculateSalary()
            );
        }
    }
}
