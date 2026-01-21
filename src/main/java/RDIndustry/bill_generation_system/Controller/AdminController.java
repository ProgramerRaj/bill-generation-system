package RDIndustry.bill_generation_system.Controller;

import RDIndustry.bill_generation_system.DTO.Request.AdminLoginRequestDTO;
import RDIndustry.bill_generation_system.DTO.Request.ChangePasswordRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.AdminProfileResponseDTO;
import RDIndustry.bill_generation_system.Service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@Validated
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody @Valid AdminLoginRequestDTO request)
    {
        return ResponseEntity.ok(adminService.login(request));
    }
    @GetMapping("/profile")
    public ResponseEntity<AdminProfileResponseDTO> getProfile(
            @PathVariable Integer adminId){
        return new ResponseEntity<>(adminService.getProfile(adminId), HttpStatus.OK);
    }
    @PutMapping("/change-password/{adminId}")
    public ResponseEntity<?> changePassword(
            @PathVariable Integer adminId,
            @RequestBody @Valid ChangePasswordRequestDTO request){

        adminService.changePassword(adminId,request);
        return ResponseEntity.ok("Password changed successfully");
    }

}
