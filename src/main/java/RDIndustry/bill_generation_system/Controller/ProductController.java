package RDIndustry.bill_generation_system.Controller;

import RDIndustry.bill_generation_system.DTO.Request.ProductRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.ProductResponseDTO;
import RDIndustry.bill_generation_system.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/products")
@Validated
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/add/{adminId}")
    public ResponseEntity<String> addProduct(
            @RequestBody @Valid ProductRequestDTO request,
            @PathVariable Integer adminId) {
        productService.addProduct(request, adminId);
        return new ResponseEntity<>("Product Successfully Added", HttpStatus.CREATED);
    }

    @PostMapping("/add-all/{adminId}")
    public ResponseEntity<String> addAllProducts(
            @RequestBody @Valid List<ProductRequestDTO> request,
            @PathVariable Integer adminId) {
        productService.addAllProducts(request, adminId);
        return new ResponseEntity<>("All products successfully added", HttpStatus.CREATED);
    }

    @GetMapping("/get-by-id")
    public ResponseEntity<ProductResponseDTO> getProduct(
            @RequestParam Integer adminId,
            @RequestParam Integer productId) {
        return new ResponseEntity<>(productService.getProduct(adminId, productId), HttpStatus.FOUND);
    }

    @PutMapping("/update-by-id")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @RequestParam Integer adminId,
            @RequestParam Integer productId,
            @RequestBody @Valid ProductRequestDTO request) {
        return new ResponseEntity<>(productService.updateProduct(adminId, productId, request),HttpStatus.OK);
    }

    @DeleteMapping("/delete-by-id")
    public ResponseEntity<String> deleteProduct(
            @RequestParam Integer adminId,
            @RequestParam Integer productId)
    {
        productService.deleteProduct(adminId,productId);
        return new ResponseEntity<>("Your Product Successfully deleted",HttpStatus.OK);
    }
    @PutMapping("/restore-by-id")
    public ResponseEntity<String> restoreProduct(
            @RequestParam Integer adminId,
            @RequestParam Integer productId)
    {
        productService.restoreProduct(adminId,productId);
        return new ResponseEntity<>("Your Product Successfully restored",HttpStatus.OK);
    }

    @GetMapping("/count-pro/{adminId}")
    public ResponseEntity<Integer> countProducts(@PathVariable Integer adminId){
            int val = productService.countProducts(adminId);
            return ResponseEntity.ok(val);
    }
}
