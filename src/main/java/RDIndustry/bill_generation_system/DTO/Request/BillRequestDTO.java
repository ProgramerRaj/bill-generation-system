package RDIndustry.bill_generation_system.DTO.Request;

import RDIndustry.bill_generation_system.DTO.Wrapper.BillItemWrapper;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

import java.util.List;

public class BillRequestDTO {
    @NotBlank(message = "Customer name required")
    private String cusName;

    @NotBlank(message = "Customer phone-num required")
    @Pattern(regexp = "^[6-9]\\d{9}$",message = "Invalid phone-num")
    private String phoneNo;

    @NotEmpty(message = "Items required")
    @Valid
    private List<BillItemWrapper> items;

    //getter/setter

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public List<BillItemWrapper> getItems() {
        return items;
    }

    public void setItems(List<BillItemWrapper> items) {
        this.items = items;
    }
}
