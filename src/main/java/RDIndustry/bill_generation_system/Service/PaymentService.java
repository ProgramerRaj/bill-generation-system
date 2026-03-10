package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Request.PaymentRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.PaymentResponseDTO;
import RDIndustry.bill_generation_system.Enums.OrderStatus;
import RDIndustry.bill_generation_system.Enums.PaymentStatus;
import RDIndustry.bill_generation_system.Exception.InsufficientStockException;
import RDIndustry.bill_generation_system.Model.Bill;
import RDIndustry.bill_generation_system.Model.BillItem;
import RDIndustry.bill_generation_system.Model.Payment;
import RDIndustry.bill_generation_system.Model.Product;
import RDIndustry.bill_generation_system.Repository.BillRepo;
import RDIndustry.bill_generation_system.Repository.PaymentRepo;
import RDIndustry.bill_generation_system.Repository.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private BillRepo billRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private PaymentRepo paymentRepo;

    @Autowired
    private NotificationService notificationService;

    @Transactional
    public PaymentResponseDTO makePayment(PaymentRequestDTO request) {

        Bill bill = billRepo.findById(request.getBillId())
                .orElseThrow(() -> new RuntimeException("Bill not found with id: " + request.getBillId()));

        // Already paid check
        if (bill.getStatus() == OrderStatus.COMPLETED) {
            throw new RuntimeException("Bill already paid with id: "+request.getBillId());
        }
        // Recheck Product-Stock At Payment Time
        if(!checkProStock(bill.getBillItems())){
            throw new InsufficientStockException("!Low Stock in Some Product's");
        }
        // Dummy Payment Gateway
        boolean paymentSuccess = dummyPaymentGateway();

        if (!paymentSuccess) {
            return new PaymentResponseDTO(bill.getId(),
                    PaymentStatus.FAIL.toString(),
                    "Payment failed, please try again");
        }
        // Reduce stock
        for (BillItem item : bill.getBillItems()) {
            Product product = item.getProduct();

            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            productRepo.save(product);
        }

        // Save Payment
        Payment payment = new Payment();
        payment.setBill(bill);
        payment.setPaymentMode(request.getPaymentMode());
        payment.setPaymentStatus(PaymentStatus.SUCCESS);
        payment.setPaidAmount(bill.getFinalAmount());
        payment.setPaymentDate(LocalDateTime.now());
        paymentRepo.save(payment);

        // Update Bill Status
        bill.setStatus(OrderStatus.COMPLETED);
        bill.setPayment(payment);
        billRepo.save(bill);

        // send payment notification to customer
        try {
            notificationService.sendPaySuccessMessageToCustomer(bill);
        } catch (RuntimeException e) {
            System.out.println("Whatsapp notification failed: "+e.getMessage());
        }

        // send mail message to customer
        if(bill.getCustomer().getMailId() != null) {

            try {
                notificationService.sendMailToCustomer(bill);
            } catch (RuntimeException e) {
                System.out.println("Mail notification failed: "+e.getMessage());
            }
        }

        //send stock-report (csv file) to admin
        try {
            notificationService.stockReportMailToAdmin();
        } catch (Exception e) {
            System.out.println("stock report file sending failed...");
        }

        return new PaymentResponseDTO(bill.getId(), PaymentStatus.SUCCESS.toString(), "Payment successful");
    }

    // Dummy Payment Methode
    private boolean dummyPaymentGateway() {
        return Math.random() > 0.3; // 70% success
    }

    // Check Pro-Stock
    private boolean checkProStock(List<BillItem> billItems){
        for (BillItem item : billItems) {
            Product product = item.getProduct();

            if(product.getStockQuantity() < item.getQuantity()){
                return false;
            }
        }
        return true;
    }
}
