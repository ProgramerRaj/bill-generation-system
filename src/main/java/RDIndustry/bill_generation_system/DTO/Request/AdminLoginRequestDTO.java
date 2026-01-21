package RDIndustry.bill_generation_system.DTO.Request;

import jakarta.validation.constraints.NotBlank;

public class AdminLoginRequestDTO {
    @NotBlank(message = "Username Required")
    private String username;
    @NotBlank(message = "Password Required")
    private String password;

    //getter/setter

    public @NotBlank(message = "Username Required") String getUsername() {
        return username;
    }

    public void setUsername(@NotBlank(message = "Username Required") String username) {
        this.username = username;
    }

    public @NotBlank(message = "Password Required") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "Password Required") String password) {
        this.password = password;
    }
}
