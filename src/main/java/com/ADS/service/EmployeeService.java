package com.ADS.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.ADS.entity.Employee;
import com.ADS.repository.EmployeeRepository;
@Service



public class EmployeeService {
@Autowired
private EmployeeRepository employeeRepository;
 // ADD EMPLOYEE
public Employee addEmployee(Employee employee) {
	return employeeRepository.save(employee);
}
	
	// GET ALL EMPLOYEES
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}
	// GET EMPLOYEE BY ID
	public Employee getEmployeeById(int id) {
		return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found" ));
		
}
	//UPDATE EMPLOYEE
	public Employee updateEmployee(int id, Employee employee) {

	    Employee existingEmployee = employeeRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

	    existingEmployee.setName(employee.getName());
	    existingEmployee.setDepartment(employee.getDepartment());
	    existingEmployee.setEmail(employee.getEmail());

	    return employeeRepository.save(existingEmployee);
	
	}
	// DELETE EMPLOYEE
	public void deleteEmployee(int id) {
		employeeRepository.deleteById(id);
	}
}
