package RDIndustry.bill_generation_system.DTO.Response;

import RDIndustry.bill_generation_system.Model.Customer;

public class CustomerResponseDTO {
    private Integer customerId;
    private String customerName;
    private String phoneNo;
    private String mailId;
    private String address;

    public CustomerResponseDTO(Customer customer) {
        customerId = customer.getId();
        customerName = customer.getName();
        phoneNo = customer.getPhoneNo();
        mailId = customer.getMailId();
        address = customer.getAddress();
    }

    public String getMailId() {
        return mailId;
    }

    public void setMailId(String mailId) {
        this.mailId = mailId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
