package RDIndustry.bill_generation_system.DTO.Response;

public class PaymentResponseDTO {
    private Integer billId;
    private String paymentStatus;
    private String message;

    public PaymentResponseDTO(int id, String name, String message) {
        billId = id;
        paymentStatus = name;
        this.message = message;
    }

    //getter/setter

    public Integer getBillId() {
        return billId;
    }

    public void setBillId(Integer billId) {
        this.billId = billId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
