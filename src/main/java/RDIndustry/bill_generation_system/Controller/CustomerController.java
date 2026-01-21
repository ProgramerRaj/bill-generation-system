package RDIndustry.bill_generation_system.Controller;

import RDIndustry.bill_generation_system.DTO.Request.CustomerRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.CustomerResponseDTO;
import RDIndustry.bill_generation_system.Service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@Validated
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Add Customer
    @PostMapping("/add")
    public ResponseEntity<String> addCustomer(
            @RequestBody @Valid CustomerRequestDTO dto) {

        customerService.addCustomer(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Customer added successfully");
    }

    // Get Customer by cus-Id
    @GetMapping("/get/{cusId}")
    public ResponseEntity<CustomerResponseDTO> getCustomer(
            @PathVariable Integer cusId) {

        return ResponseEntity.ok(customerService.getCustomer(cusId));
    }

    // Get Customer by Phone Number
    @GetMapping("/get-by-phone/{phoneNo}")
    public ResponseEntity<CustomerResponseDTO> getCustomerByPhone(
            @PathVariable String phoneNo) {

        return ResponseEntity.ok(
                customerService.getCustomerByPhone(phoneNo));
    }

    // Get All Customers
    @GetMapping("/get-all")
    public ResponseEntity<List<CustomerResponseDTO>> getAllCustomers() {

        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    // Update Customer
    @PutMapping("/update/{cusId}")
    public ResponseEntity<String> updateCustomer(
            @PathVariable Integer cusId,
            @RequestBody @Valid CustomerRequestDTO request) {

        customerService.updateCustomer(cusId, request);
        return ResponseEntity.ok("Customer updated successfully");
    }

    // Delete Customer
    @DeleteMapping("/delete/{cusId}")
    public ResponseEntity<String> deleteCustomer(
            @PathVariable Integer cusId) {

        customerService.deleteCustomer(cusId);
        return ResponseEntity.ok("Customer deleted successfully");
    }
}
