package model;

public class Manager extends Employee{
	private double bonus;
	public Manager(Long id, String name, String email, String department, double salary, String role, double bonus) {
		super(id,name,email,department,salary,role);
		this.bonus=bonus;
		
	}

}
