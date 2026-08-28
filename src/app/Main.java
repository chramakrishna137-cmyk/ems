package app;
import model.Employee;
import repository.InMemoryEmployeeRepository;
import service.EmployeeService;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService(new InMemoryEmployeeRepository());

        // 1. Create Employees
        Employee e1 = service.addEmployee(new Employee(null, "Alice", "alice@example.com", "Engineering", 85000, "Backend Dev"));
        Employee e2 = service.addEmployee(new Employee(null, "Bob", "bob@example.com", "Design", 70000, "UI Designer"));

        System.out.println("--- All Employees ---");
        service.getAllEmployees().forEach(System.out::println);

        // 2. Update Salary
        System.out.println("\n--- Updated Alice's Salary ---");
        service.updateSalary(e1.getId(), 95000);
        System.out.println(service.getEmployeeById(e1.getId()).orElse(null));

        // 3. Delete Bob
        System.out.println("\n--- Delete Bob ---");
        service.deleteEmployee(e2.getId());
        System.out.println("Remaining: " + service.getAllEmployees());
    }
}