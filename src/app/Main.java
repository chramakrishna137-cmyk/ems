package app;
import model.*;
import repository.InMemoryEmployeeRepository;
import service.EmployeeService;

public class Main {
    public static void main(String[] args) {
    	
    	Car car=new Car();
    	car.run();
    	
    	Shape s=new Circle(8);
    	Shape r=new Rectangle(3,4);
    	System.out.println(s.area());
    	System.out.println(r.area());
    	
    	
    	
    	Payment p1=new UPIPayment();
    	p1.pay(50000);
    	Payment p2=new CreditCardPayment();
    	p2.pay(80000);
    	
    	Employee e=new Employee(101L,
    		    "RK",
    		    "rk@gmail.com",
    		    "IT",
    		    50000,
    		    "Developer");
    	Employee e3=new Employee(123L,"Bob","Bob@mail.com");
    	Manager m=new Manager(101L,
    		    "RK",
    		    "rk@gmail.com",
    		    "IT",
    		    50000,
    		    "Manager",100000);
    	System.out.println(m);
    	System.out.println(e);
    	System.out.println(e3);
    	e.setSalary(60000);
    	System.out.println(e);
    	System.out.println(e.getSalary());
        EmployeeService service = new EmployeeService(new InMemoryEmployeeRepository());

        // 1. Create Employees
        Employee e1 = service.addEmployee(new Employee(101L, "Alice", "alice@example.com", "Engineering", 85000, "Backend Dev"));
        Employee e2 = service.addEmployee(new Employee(102L, "Bob", "bob@example.com", "Design", 70000, "UI Designer"));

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