package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.Model.Bill;
import RDIndustry.bill_generation_system.Model.Product;
import RDIndustry.bill_generation_system.Repository.ProductRepo;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private ProductRepo productRepo;

    @Value("${twilio.phone.number}")
    private String fromNumber;

    @Value("${twilio.whatsapp.number}")
    private String fromWhatsapp;

    private JavaMailSender mailSender;

    // admin mail
    @Value("${spring.mail.username}")
    private String from;

    //custructor
    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // -------Low stock alert-------
    @Async
    public void sendStockAlertSmsToAdmin(String toNumber,String message){

        //for thread check
        System.out.println("send_StockAlert_Sms_toAdmin..."+Thread.currentThread().getName());

        Message.creator(
                new PhoneNumber(toNumber),
                new PhoneNumber(fromNumber),
                message
        ).create();
    }

    //------customer payment success message-------
    @Async
    public void sendPaySuccessMessageToCustomer(Bill cusBill){

        //for thread check
        System.out.println("send_paySuccessMessage_toCustomer..."+Thread.currentThread().getName());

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

    //--------mail service----------
    @Async
    public void sendMailToCustomer(Bill bill){

        //for thread check
        System.out.println("send_mail_toCustomer..."+Thread.currentThread().getName());

        //message body
        String message =
                "Dear " + bill.getCustomer().getName() + ",\n\n" +
                "Your payment has been successfully completed.\n" +
                "Bill ID: " + bill.getId() + "\n" +
                "Amount Paid: ₹" + bill.getFinalAmount() + "\n\n" +
                "Thank you for shopping with us.\n\n" +
                "Regards,\nRD Industry";


        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(bill.getCustomer().getMailId());
        mailMessage.setSubject("Payment Successful Notification");
        mailMessage.setText(message);
        mailMessage.setFrom(from);

        mailSender.send(mailMessage);
    }

    //-------------Call report methode----------------------------
    @Async
    public void stockReportMailToAdmin() throws Exception{

        //for thread check
        System.out.println("Stock_-Report_Mail_ToAdmin..."+Thread.currentThread().getName());

        File file = genStockReport();
        MimeMessage message = mailSender.createMimeMessage();

        MimeMessageHelper helper = new MimeMessageHelper(message,true);

        helper.setTo(from); // admin mail_id
        helper.setFrom(from);
        helper.setSubject("Product Stock Report");
        helper.setText("Please find attached latest stock report");
        helper.addAttachment("stock-report.csv",file);

        mailSender.send(message);
    }

    //-------------Generate Stock-Report CSV File-----------------
    public File genStockReport() throws IOException {

        //auto-create folder
        File folder = new File("reports");
        if(!folder.exists()){
            folder.mkdir();
        }

        String filePath = "reports/stock-report.csv";
        File file = new File(filePath);

        FileWriter writer = new FileWriter(file);
        writer.append("Stock-Report Generated At: ")
                        .append(String.valueOf(LocalDateTime.now()))
                        .append("\n\n")
                        .append("Product Name, Current Stock, Threshold")
                        .append("\n");

        List<Product> products = productRepo.findAll();

        for(Product product : products){
            writer.append(product.getProName())
                    .append(',')
                    .append(String.valueOf(product.getStockQuantity()))
                    .append(',')
                    .append(String.valueOf(product.getThreshold()))
                    .append("\n");
        }

        writer.flush();
        writer.close();

        return file;
    }
}