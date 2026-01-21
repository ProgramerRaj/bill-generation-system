package RDIndustry.bill_generation_system.DTO.Wrapper;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BillItemWrapper {
    @NotNull(message = "Product-Id required")
    private Integer proId;

    @NotNull(message = "Product-Quantity required")
    @Positive(message = "Invalid product quantity")
    private Integer proQuantity;

    //getter/setter

    public Integer getProId() {
        return proId;
    }

    public void setProId(Integer proId) {
        this.proId = proId;
    }

    public Integer getProQuantity() {
        return proQuantity;
    }

    public void setProQuantity(Integer proQuantity) {
        this.proQuantity = proQuantity;
    }
}
