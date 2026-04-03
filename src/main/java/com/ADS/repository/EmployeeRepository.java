package com.ADS.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ADS.entity.Employee;
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	
	
	
}
