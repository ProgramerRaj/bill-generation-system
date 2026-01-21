package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Request.PaymentRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.PaymentResponseDTO;
import RDIndustry.bill_generation_system.Enums.OrderStatus;
import RDIndustry.bill_generation_system.Enums.PaymentStatus;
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
        // Dummy Payment Gateway
        boolean paymentSuccess = dummyPaymentGateway();

        if (!paymentSuccess) {
            return new PaymentResponseDTO(bill.getId(), PaymentStatus.FAIL.toString(), "Payment failed, please try again");
        }
        // send payment notification to customer
        notificationService.sendPaySuccessMessageToCustomer(bill);

        // Reduce stock
        for (BillItem item : bill.getBillItems()) {
            Product product = item.getProduct();

            //Re-check product stock at payment-time
            if (product.getStockQuantity() < item.getQuantity()) {
                throw new RuntimeException(
                        "Stock insufficient during payment for product: " +
                                product.getProName());
            }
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

        return new PaymentResponseDTO(bill.getId(), PaymentStatus.SUCCESS.toString(), "Payment successful");
    }

    // Dummy Payment API
    private boolean dummyPaymentGateway() {
        return Math.random() > 0.3; // 70% success
    }
}
