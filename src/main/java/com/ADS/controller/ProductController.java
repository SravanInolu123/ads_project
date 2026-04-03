package com.ADS.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ADS.dto.ProductDTO;
import com.ADS.entity.Product;
import com.ADS.service.ProductService;
import com.ADS.entity.ProductStatus;
import com.ADS.dto.DashboardDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.ADS.repository.ProductRepository;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ADD PRODUCT
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    // GET ALL PRODUCTS
    @GetMapping("/all")
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProductsDTO();
    }

    // UPDATE PRODUCT
    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable int id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // DELETE PRODUCT
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }

    // ASSIGN PRODUCT
    @PutMapping("/{productId}/assign/{employeeId}")
    public ProductDTO assignProduct(@PathVariable int productId,
                                    @PathVariable int employeeId) {
        return productService.assignProduct(productId, employeeId);
    }

    // UNASSIGN PRODUCT
    @PutMapping("/{productId}/unassign")
    public Product unassignProduct(@PathVariable int productId) {
        return productService.unassignProduct(productId);
    }

    // PRODUCTS BY EMPLOYEE
    @GetMapping("/employee-products")
    public List<Product> getProductsByEmployee(@RequestParam int employeeId) {
        return productService.getProductsByEmployeeId(employeeId);
    }

    // PRODUCTS BY STATUS
    @GetMapping("/products-by-status")
    public List<Product> getProductsByStatus(@RequestParam String status) {
        return productService.getProductsByStatus(status);
    }
    @PutMapping("/{id}/status")
    public Product updateStatus(@PathVariable int id, @RequestParam String status) {
        return productService.updateStatus(id, status);
    }
    @GetMapping("/dashboard")
    public DashboardDTO getDashboard() {
        return productService.getDashboard();
    }
    @GetMapping
    public Page<Product> getAllProducts(Pageable pageable) {
        return productService.getAllProducts(pageable);
    }
    }
