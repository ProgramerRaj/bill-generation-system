package RDIndustry.bill_generation_system.Exception;

public class AdminNotFoundException extends RuntimeException{
    public AdminNotFoundException() {
        super("Admin not found");
    }
}
