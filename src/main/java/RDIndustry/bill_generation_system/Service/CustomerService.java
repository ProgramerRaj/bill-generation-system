package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Request.CustomerRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.CustomerResponseDTO;
import RDIndustry.bill_generation_system.Exception.CustomerNotFoundException;
import RDIndustry.bill_generation_system.Exception.DuplicateCustomerException;
import RDIndustry.bill_generation_system.Model.Customer;
import RDIndustry.bill_generation_system.Repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    // Add Customer
    @Transactional
    public void addCustomer(CustomerRequestDTO request) {

        if (customerRepo.existsByPhoneNo(request.getPhoneNo())) {
            throw new DuplicateCustomerException("Customer already exists with phone number");
        }
        Customer customer = new Customer();
        customer.setName(request.getCusName());
        customer.setPhoneNo(request.getPhoneNo());
        customer.setMailId(request.getMailId());
        customer.setAddress(request.getAddress());

        customerRepo.save(customer);
    }

    // Get Customer by cus-id
    public CustomerResponseDTO getCustomer(Integer id) {

        Customer customer = customerRepo.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found"));

        return new CustomerResponseDTO(customer);
    }

    // Get Customer by Phone
    public CustomerResponseDTO getCustomerByPhone(String phoneNo) {

        Customer customer = customerRepo.findByPhoneNo(phoneNo)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found"));

        return new CustomerResponseDTO(customer);
    }

    // Get All Customers
    @Transactional
    public List<CustomerResponseDTO> getAllCustomers() {

        List<CustomerResponseDTO> dtoList = new ArrayList<>();
        for(Customer customer : customerRepo.findAll()){
            CustomerResponseDTO dto = new CustomerResponseDTO(customer);
            dtoList.add(dto);
        }
        return dtoList;
    }

    // Update Customer
    @Transactional
    public void updateCustomer(Integer cusId, CustomerRequestDTO request) {

        Customer customer = customerRepo.findById(cusId)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found"));

        customer.setName(request.getCusName());
        customer.setAddress(request.getAddress());

        customerRepo.save(customer);
    }

    // Delete Customer
    @Transactional
    public void deleteCustomer(Integer id) {

        Customer customer = customerRepo.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException("Customer not found"));

        customerRepo.delete(customer);
    }

}
