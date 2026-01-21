package RDIndustry.bill_generation_system.DTO.Request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProductRequestDTO {

    @NotBlank(message = "Product name required")
    private String productName;

    @NotNull(message = "Product-Quantity Required")
    @Min(value = 0,message = "Product quantity can't be negative")
    private Integer quantity;

    @Min(value = 0,message = "Threshold must be zero or more")
    private Integer threshold;

    @NotNull(message = "Product price Required")
    @Positive(message = "Product price must be grater than zero")
    private Integer price;

    //getter/setter

    public @NotBlank(message = "Product name required") String getProductName() {
        return productName;
    }

    public void setProductName(@NotBlank(message = "Product name required") String productName) {
        this.productName = productName;
    }

    public @NotNull(message = "Product-Quantity Required") @Min(value = 0, message = "Product quantity can't be negative") Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(@NotNull(message = "Product-Quantity Required") @Min(value = 0, message = "Product quantity can't be negative") Integer quantity) {
        this.quantity = quantity;
    }

    public @Min(value = 0, message = "Threshold must be zero or more") Integer getThreshold() {
        return threshold;
    }

    public void setThreshold(@Min(value = 0, message = "Threshold must be zero or more") Integer threshold) {
        this.threshold = threshold;
    }

    public @NotNull(message = "Product price Required") @Positive(message = "Product price must be zero or more") Integer getPrice() {
        return price;
    }

    public void setPrice(@NotNull(message = "Product price Required") @Positive(message = "Product price must be zero or more") Integer price) {
        this.price = price;
    }
}
