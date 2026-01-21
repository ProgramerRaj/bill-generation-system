package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.Model.Bill;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Value("${twilio.phone.number}")
    private String fromNumber;

    @Value("${twilio.whatsapp.number}")
    private String fromWhatsapp;

    // -------Low stock alert-------
    public void sendStockAlertSmsToAdmin(String toNumber,String message){
        Message.creator(
                new PhoneNumber(toNumber),
                new PhoneNumber(fromNumber),
                message
        ).create();
    }
    //------customer payment success message-------
    public void sendPaySuccessMessageToCustomer(Bill cusBill){
        String message =
                "Payment Successful!\n\n" +
                        "Bill ID: " + cusBill.getId() + "\n" +
                        "Total Amount: " + cusBill.getFinalAmount() + "\n" +
                        "Thank you for shopping with us";
        String toWhatsapp = cusBill.getCustomer().getPhoneNo();

        Message.creator(
                new PhoneNumber("whatsapp:+91"+toWhatsapp),
                new PhoneNumber(fromWhatsapp),
                message).create();
    }
}
