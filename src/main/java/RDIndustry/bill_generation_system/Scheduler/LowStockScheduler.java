package RDIndustry.bill_generation_system.Scheduler;

import RDIndustry.bill_generation_system.DTO.Wrapper.StockReportDTO;
import RDIndustry.bill_generation_system.Service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LowStockScheduler {

    @Autowired
    private StockService stockService;

    // Low stock product
    @Scheduled(cron = "0 * * * * ?")
    public void sendAlertMessageToAdmin(){
        stockService.findLowStockProducts();
    }
}
