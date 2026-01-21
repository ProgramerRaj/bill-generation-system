package RDIndustry.bill_generation_system.DTO.Response;

import RDIndustry.bill_generation_system.Enums.Role;
import RDIndustry.bill_generation_system.Model.Admin;

public class AdminProfileResponseDTO {
    private Integer adminId;
    private String username;
    private Role role;

    public Integer getAdminId() {
        return adminId;
    }

    public void setAdminId(Integer adminId) {
        this.adminId = adminId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public AdminProfileResponseDTO() {
    }

    public AdminProfileResponseDTO(Admin admin) {
        adminId = admin.getAdminId();
        username = admin.getUsername();
        role = admin.getRole();
    }
}
