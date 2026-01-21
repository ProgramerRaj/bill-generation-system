package RDIndustry.bill_generation_system.DTO.Response;

import RDIndustry.bill_generation_system.DTO.Wrapper.BillItemWrapper;
import RDIndustry.bill_generation_system.Model.Bill;
import RDIndustry.bill_generation_system.Model.BillItem;

import java.util.ArrayList;
import java.util.List;

public class BillResponseDTO {
    private Integer billId;
    private String customerName;
    private String phoneNum;
    private String deliveryAddress;
    private List<BillItemWrapper> items;
    private Double totalAmount;
    private Double gstAmount;
    private Double finalAmount;

    // getter/setter

    public BillResponseDTO(Bill bill) {
        billId = bill.getId();
        customerName = bill.getCustomer().getName();
        phoneNum = bill.getCustomer().getPhoneNo();
        deliveryAddress = bill.getCustomer().getAddress();
        items = initializeItem(bill.getBillItems());
        totalAmount = bill.getTotalAmount();
        gstAmount = bill.getGstAmount();
        finalAmount = bill.getFinalAmount();
    }

    //initialize bill-item
    public List<BillItemWrapper> initializeItem(List<BillItem> items){
        List<BillItemWrapper> list = new ArrayList<>();
        for(BillItem item : items){
            BillItemWrapper itemWrapper = new BillItemWrapper();
            itemWrapper.setProId(item.getProduct().getId());
            itemWrapper.setProQuantity(item.getQuantity());
            list.add(itemWrapper);
        }
        return list;
    }

    public Integer getBillId() {
        return billId;
    }

    public void setBillId(Integer billId) {
        this.billId = billId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public List<BillItemWrapper> getItems() {
        return items;
    }

    public void setItems(List<BillItemWrapper> items) {
        this.items = items;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Double getGstAmount() {
        return gstAmount;
    }

    public void setGstAmount(Double gstAmount) {
        this.gstAmount = gstAmount;
    }

    public Double getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(Double finalAmount) {
        this.finalAmount = finalAmount;
    }

    public BillResponseDTO() {
    }
}
