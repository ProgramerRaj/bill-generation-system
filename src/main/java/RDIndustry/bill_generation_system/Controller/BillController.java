package RDIndustry.bill_generation_system.Controller;

import RDIndustry.bill_generation_system.DTO.Request.BillRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.BillResponseDTO;
import RDIndustry.bill_generation_system.Service.BillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bills")
@Validated
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping("/generate")
    public ResponseEntity<BillResponseDTO> generateBill(
            @RequestBody @Valid BillRequestDTO request
    ){
        BillResponseDTO response = billService.generateBill(request);
        return ResponseEntity.status(HttpStatus.CREATED).
                body(response);
    }
}
