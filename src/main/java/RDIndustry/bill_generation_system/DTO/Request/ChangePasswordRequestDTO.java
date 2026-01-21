package RDIndustry.bill_generation_system.DTO.Request;

import jakarta.validation.constraints.NotBlank;

public class ChangePasswordRequestDTO {

    @NotBlank(message = "Pls Enter Your Old Password")
    private String oldPassword;

    @NotBlank(message = "Pls Enter Your New Password")
    private String newPassword;

    @NotBlank(message = "Pls Enter Your Confirm Password")
    private String confirmPassword;

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
