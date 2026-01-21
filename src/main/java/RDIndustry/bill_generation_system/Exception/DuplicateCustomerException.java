package RDIndustry.bill_generation_system.Exception;

public class DuplicateCustomerException extends RuntimeException {
  public DuplicateCustomerException(String message) {
    super(message);
  }
}
