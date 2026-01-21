package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Request.AdminLoginRequestDTO;
import RDIndustry.bill_generation_system.DTO.Request.ChangePasswordRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.AdminProfileResponseDTO;
import RDIndustry.bill_generation_system.Exception.AdminNotFoundException;
import RDIndustry.bill_generation_system.Exception.InvalidPasswordException;
import RDIndustry.bill_generation_system.Exception.InvalidUsernameException;
import RDIndustry.bill_generation_system.Model.Admin;
import RDIndustry.bill_generation_system.Repository.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepo;

    @Transactional
    public String login(AdminLoginRequestDTO request){

        Admin admin = adminRepo.findByUsername(request.getUsername())
                .orElseThrow(()->new InvalidUsernameException("Invalid username"));

        if (!admin.getPassword().equals(request.getPassword())){
            throw new InvalidPasswordException("Invalid Password");
        }

        return "Login Successful";
    }
    @Transactional
    public AdminProfileResponseDTO getProfile(Integer adminId){
        Admin admin = adminRepo.findById(adminId).
                orElseThrow(()->new AdminNotFoundException());

        return new AdminProfileResponseDTO(admin);
    }

    @Transactional
    public void changePassword(Integer adminId,ChangePasswordRequestDTO request){
        Admin admin = adminRepo.findById(adminId)
                .orElseThrow(()-> new AdminNotFoundException());

        //match old-password
        if(!admin.getPassword().equals(request.getOldPassword())){
            throw new InvalidPasswordException("Invalid Old-password");
        }
        //check new and confirm password same or not
        if(!request.getNewPassword().equals(request.getConfirmPassword())){
            throw new InvalidPasswordException("New-password and Confirm-password must be same");
        }
        //match admin old and new password same or not
        if(admin.getPassword().equals(request.getNewPassword())){
            throw new InvalidPasswordException("New-password must be different");
        }

        admin.setPassword(request.getNewPassword());
    }
}
