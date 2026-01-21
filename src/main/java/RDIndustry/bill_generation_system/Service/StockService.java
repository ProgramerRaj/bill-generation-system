package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Wrapper.StockReportDTO;
import RDIndustry.bill_generation_system.Enums.ProductStockStatus;
import RDIndustry.bill_generation_system.Exception.ProductNotFoundException;
import RDIndustry.bill_generation_system.Model.Product;
import RDIndustry.bill_generation_system.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private NotificationService notificationService;

    @Value("${admin.mobile.number}")
    private String adminMobile;

    public void findLowStockProducts(){
        List<Product> products = productRepo.findLowStockProducts();

        if(products.isEmpty()){
            return;
        }
        StringBuilder message = new StringBuilder();
        message.append("*LOW STOCK ALERT*\n\n");

        for(Product p : products){
            message.append("Product: ").append(p.getProName()).append("\n")
                    .append("Stock: ").append(p.getStockQuantity()).append("\n")
                    .append("Threshold: ").append(p.getThreshold()).append("\n\n");
        }
        notificationService.sendStockAlertSmsToAdmin(adminMobile, message.toString());
    }

    public List<StockReportDTO> generateStockReport(){
        List<Product> products = productRepo.findAll();
        if(products.isEmpty()){
            throw new ProductNotFoundException("No Product Found");
        }

        List<StockReportDTO> report = new ArrayList<>();
        for(Product product : products){
            StockReportDTO dto = new StockReportDTO();
            dto.setProductName(product.getProName());
            dto.setCurrentStock(product.getStockQuantity());
            dto.setThreshold(product.getThreshold());

            if(product.getStockQuantity() <= product.getThreshold()){
                dto.setStockStatus(ProductStockStatus.LOW.toString());
            }
            else{
                dto.setStockStatus(ProductStockStatus.OK.toString());
            }
            report.add(dto);
        }
        return report;
    }
}
