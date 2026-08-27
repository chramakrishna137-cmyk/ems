package repository;
import java.util.List;
import java.util.Optional;
import model.Employee;


public interface EmployeeRepository {
	
	Employee save(Employee employee);
	Optional<Employee> findById(Long id);
	List<Employee> findAll();
	boolean deleteById(Long id);

}
