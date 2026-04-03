package com.ADS.service;

import java.util.List;






import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ADS.entity.Employee;
import com.ADS.entity.Product;
import com.ADS.repository.EmployeeRepository;
import com.ADS.repository.ProductRepository;
import com.ADS.dto.ProductDTO;
import com.ADS.entity.ProductStatus;
import com.ADS.exception.ResourceNotFoundException;
import com.ADS.exception.ProductAlreadyAssignedException;
import com.ADS.dto.DashboardDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ProductService {

    @Autowired
    
    private ProductRepository productRepository;

    @Autowired
    private EmployeeRepository employeeRepository;
    public List<ProductDTO> getAllProductsDTO(){
    	return productRepository.findAll().stream().map(this::convertToDTO).toList();
    }

    // ADD PRODUCT
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    // GET ALL PRODUCTS
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // DELETE PRODUCT
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    // UPDATE PRODUCT
    public Product updateProduct(int id, Product product) {
        Product existingProduct = productRepository.findById(id).orElse(null);

        if (existingProduct != null) {
            existingProduct.setName(product.getName());
            existingProduct.setPrice(product.getPrice());
            existingProduct.setCategory(product.getCategory());
            existingProduct.setQuantity(product.getQuantity());
            existingProduct.setStatus(product.getStatus());

            return productRepository.save(existingProduct);
        }

        return null;
    }

    // ASSIGN PRODUCT TO EMPLOYEE
    public ProductDTO assignProduct(int productId, int employeeId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));

        if (product.getStatus() == ProductStatus.ASSIGNED) {
            throw new ProductAlreadyAssignedException("Product is already assigned");
        }

        product.setEmployee(employee);
        product.setStatus(ProductStatus.ASSIGNED);

        Product savedProduct = productRepository.save(product);

        return convertToDTO(savedProduct);  // ✅ return DTO
    }
    public Product unassignProduct(int productId) {

        // 1. Get product
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // 2. Check if already unassigned
        if (product.getStatus() == ProductStatus.AVAILABLE) {
            throw new RuntimeException("Product is already unassigned");
        }

        // 3. Remove employee
        product.setEmployee(null);

        // 4. Update status
        product.setStatus(ProductStatus.AVAILABLE);

        // 5. Save
        return productRepository.save(product);
    }

    // GET PRODUCT BY ID
    public ProductDTO getProductById(int id) {
        Product product= productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return convertToDTO(product);
    }

    // GET PRODUCTS BY EMPLOYEE
    public List<Product> getProductsByEmployeeId(int employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        return productRepository.findByEmployee(employee);
    }

    // GET PRODUCTS BY STATUS
    public List<Product> getProductsByStatus(String status) {
        return productRepository.findByStatus(status);
    }
    public ProductDTO convertToDTO(Product product) {
        ProductDTO productDTO = new ProductDTO();

        productDTO.setId(product.getId());
        productDTO.setName(product.getName());

        productDTO.setStatus(
            product.getStatus() != null 
                ? product.getStatus().name() 
                : "UNASSIGNED"
        );

        if (product.getEmployee() != null) {
            productDTO.setEmployeeName(product.getEmployee().getName());
        }

        return productDTO;
    }
    //PRODUCTBYID DTO
    public ProductDTO getProductByIdDTO(int id) {
    	Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found with id: "+id));
    	return convertToDTO(product);
    }
    public Product updateStatus(int id, String status) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        product.setStatus(ProductStatus.valueOf(status));
        return productRepository.save(product);
    }
    public DashboardDTO getDashboard() {

        DashboardDTO dto = new DashboardDTO();

        dto.setTotalProducts(productRepository.count());
        dto.setAssigned(productRepository.countByStatus(ProductStatus.ASSIGNED));
        dto.setAvailable(productRepository.countByStatus(ProductStatus.AVAILABLE));
        dto.setDamaged(productRepository.countByStatus(ProductStatus.DAMAGED));

        return dto;
    }
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }
    
}