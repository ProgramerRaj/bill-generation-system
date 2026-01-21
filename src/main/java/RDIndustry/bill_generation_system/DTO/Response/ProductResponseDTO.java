package RDIndustry.bill_generation_system.DTO.Response;

import RDIndustry.bill_generation_system.Model.Product;

public class ProductResponseDTO {
    private Integer productId;
    private String name;
    private Integer price;
    private Integer stockQuantity;
    private Integer threshold;

    //getter and setter

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Integer getThreshold() {
        return threshold;
    }

    public void setThreshold(Integer threshold) {
        this.threshold = threshold;
    }

    public ProductResponseDTO() {
    }

    public ProductResponseDTO(Product p) {
        productId = p.getId();
        name = p.getProName();
        price = p.getPrice();
        stockQuantity = p.getStockQuantity();
        threshold = p.getThreshold();
    }
}
