package RDIndustry.bill_generation_system.DTO.Wrapper;

import RDIndustry.bill_generation_system.Enums.ProductStockStatus;

public class StockReportDTO {
    private String productName;
    private Integer currentStock;
    private Integer threshold;
    private String stockStatus;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getCurrentStock() {
        return currentStock;
    }

    public void setCurrentStock(Integer currentStock) {
        this.currentStock = currentStock;
    }

    public Integer getThreshold() {
        return threshold;
    }

    public void setThreshold(Integer threshold) {
        this.threshold = threshold;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }
}
