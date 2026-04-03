package com.ADS.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ADS.entity.Product;
import com.ADS.entity.Employee;
import com.ADS.entity.ProductStatus;

public interface ProductRepository extends JpaRepository<Product, Integer> {
	 List<Product> findByEmployee(Employee employee);	
	 List<Product> findByStatus(String status);
	 long countByStatus(ProductStatus status);

}
