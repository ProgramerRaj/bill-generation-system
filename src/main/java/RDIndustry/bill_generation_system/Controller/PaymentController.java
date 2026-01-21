package RDIndustry.bill_generation_system.Controller;

import RDIndustry.bill_generation_system.DTO.Request.PaymentRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.PaymentResponseDTO;
import RDIndustry.bill_generation_system.Service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<PaymentResponseDTO> makePayment(
            @RequestBody @Valid PaymentRequestDTO request) {

        PaymentResponseDTO response = paymentService.makePayment(request);
        return ResponseEntity.ok(response);
    }
}
