package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Request.ProductRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.ProductResponseDTO;
import RDIndustry.bill_generation_system.Exception.AdminNotFoundException;
import RDIndustry.bill_generation_system.Exception.DuplicateProductException;
import RDIndustry.bill_generation_system.Exception.ProductNotFoundException;
import RDIndustry.bill_generation_system.Model.Admin;
import RDIndustry.bill_generation_system.Model.Product;
import RDIndustry.bill_generation_system.Repository.AdminRepo;
import RDIndustry.bill_generation_system.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private AdminRepo adminRepo;

    @Transactional
    public void addProduct(ProductRequestDTO request, Integer adminId) {

        Admin admin = adminRepo.findById(adminId)
                .orElseThrow(() -> new AdminNotFoundException());

        if (productRepo.existsByProName(request.getProductName())) {
            throw new DuplicateProductException("Product already exists with Name: " + request.getProductName());
        }
        Product p = new Product();
        p.setPrice(request.getPrice());
        p.setThreshold(request.getThreshold());
        p.setProName(request.getProductName());
        p.setStockQuantity(request.getQuantity());
        p.setAdmin(admin);

        productRepo.save(p);
    }

    @Transactional
    public void addAllProducts(List<ProductRequestDTO> dtoList, Integer adminId) {

        Admin admin = adminRepo.findById(adminId).
                orElseThrow(() -> new AdminNotFoundException());

        Set<String> requestNames = new HashSet<>();
        for (ProductRequestDTO dto : dtoList) {

            // Check duplicate inside request
            if (!requestNames.add(dto.getProductName())) { //if not added in set
                throw new DuplicateProductException(
                        "Duplicate product in request: " + dto.getProductName());
            }
            // Check duplicate in DB
            if (productRepo.existsByProName(dto.getProductName())) {
                throw new DuplicateProductException(
                        "Product already exists in DB: " + dto.getProductName());
            }
        }
        List<Product> products = new ArrayList<>();
        for (ProductRequestDTO dto : dtoList) {
            Product product = new Product();
            product.setProName(dto.getProductName());
            product.setPrice(dto.getPrice());
            product.setStockQuantity(dto.getQuantity());
            product.setThreshold(dto.getThreshold());
            product.setAdmin(admin);
            products.add(product);
        }
        productRepo.saveAll(products);
    }

    @Transactional
    public ProductResponseDTO getProduct(Integer adminId, Integer proId) {
        Admin admin = adminRepo.findById(adminId).
                orElseThrow(() -> new AdminNotFoundException());

        Product product = productRepo.findById(proId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with Id: " + proId));

        return new ProductResponseDTO(product);
    }

    @Transactional
    public ProductResponseDTO updateProduct(Integer adminId, Integer proId, ProductRequestDTO request) {
        Admin admin = adminRepo.findById(adminId).
                orElseThrow(() -> new AdminNotFoundException());

        Product product = productRepo.findById(proId)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with Id: " + proId));

        // Authorization check
        if (!adminId.equals(product.getAdmin().getAdminId())) {
            throw new RuntimeException("You are not authorized to update this product");
        }

        if (!product.getProName().equals(request.getProductName())
                && productRepo.existsByProName(request.getProductName())) {
            throw new DuplicateProductException(
                    "Product already exists with name: " + request.getProductName());
        }

        // Update fields
        product.setProName(request.getProductName());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getQuantity());
        product.setThreshold(request.getThreshold());

        Product p = productRepo.save(product);
        return new ProductResponseDTO(p);
    }

    @Transactional
    public void deleteProduct(Integer adminId, Integer proId) {

        Product product = productRepo.findById(proId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with Id: " + proId));

        if(!adminId.equals(product.getAdmin().getAdminId())){
            throw new RuntimeException("You are not authorized to delete this product");
        }
        product.setActive(false); // soft delete
    }
    @Transactional
    public void restoreProduct(Integer adminId, Integer proId) {

        Product product = productRepo.findById(proId)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with Id: " + proId));

        if(!adminId.equals(product.getAdmin().getAdminId())){
            throw new RuntimeException("You are not authorized to delete this product");
        }
        product.setActive(true); // soft restore
    }

    public Integer countProducts(Integer adminId){

        if(!adminRepo.existsById(adminId)){
            throw new AdminNotFoundException();
        }

        return productRepo.countProducts(adminId);
    }
}




