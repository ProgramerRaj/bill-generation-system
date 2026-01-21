package RDIndustry.bill_generation_system.Service;

import RDIndustry.bill_generation_system.DTO.Request.BillRequestDTO;
import RDIndustry.bill_generation_system.DTO.Response.BillResponseDTO;
import RDIndustry.bill_generation_system.DTO.Wrapper.BillItemWrapper;
import RDIndustry.bill_generation_system.Enums.OrderStatus;
import RDIndustry.bill_generation_system.Exception.CustomerNotFoundException;
import RDIndustry.bill_generation_system.Exception.InsufficientStockException;
import RDIndustry.bill_generation_system.Exception.ProductNotFoundException;
import RDIndustry.bill_generation_system.Model.Bill;
import RDIndustry.bill_generation_system.Model.BillItem;
import RDIndustry.bill_generation_system.Model.Customer;
import RDIndustry.bill_generation_system.Model.Product;
import RDIndustry.bill_generation_system.Repository.BillRepo;
import RDIndustry.bill_generation_system.Repository.CustomerRepo;
import RDIndustry.bill_generation_system.Repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class BillService {
    @Autowired
    private BillRepo billRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private ProductRepo productRepo;

    @Transactional
    public BillResponseDTO generateBill(BillRequestDTO request){
        Customer customer = customerRepo.findByNameAndPhoneNo(request.getCusName(), request.getPhoneNo())
                .orElseThrow(()->new CustomerNotFoundException("Customer not found with cusName: "+request.getCusName()+" and cusPhoneNum: "+request.getPhoneNo()));

        Bill bill = new Bill();
        bill.setBillDate(LocalDateTime.now());
        bill.setCustomer(customer);
        bill.setStatus(OrderStatus.PENDING);

        int totalAmount = 0;
        List<BillItem> billItems = new ArrayList<>();

        // Merge duplicate product IDs of request
        Map<Integer, Integer> productQtyMap = new HashMap<>();
        for (BillItemWrapper item : request.getItems()) {
            productQtyMap.merge(
                    item.getProId(),
                    item.getProQuantity(),
                    Integer::sum
            );
        }

        for(Map.Entry<Integer, Integer> entry : productQtyMap.entrySet()) {

            Integer productId = entry.getKey();
            Integer requiredQty = entry.getValue();

            // Find Product
            Product product = productRepo.findById(productId)
                    .orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + productId));

            // Product Active or Inactive
            if (!product.getActive()) {
                throw new RuntimeException("Product inactive: " + product.getProName());
            }

            // Check Product Stock
            if (product.getStockQuantity() < requiredQty) {
                throw new InsufficientStockException("Insufficient stock for product: " + product.getProName());
            }

            BillItem billItem = new BillItem();
            billItem.setProduct(product);
            billItem.setQuantity(requiredQty);
            billItem.setPrice(product.getPrice());
            billItem.setBill(bill);

            billItems.add(billItem);
            totalAmount += product.getPrice() * requiredQty;
        }

        // calculate GST Amount
        double gstAmount = totalAmount * 0.18;

        // calculate Final Amount
        int finalAmount = (int)(totalAmount + gstAmount);

        bill.setBillItems(billItems);
        bill.setTotalAmount(totalAmount);
        bill.setGstAmount(gstAmount);
        bill.setFinalAmount(finalAmount);

        Bill savedBill = billRepo.save(bill);

        //set bill response
        return new BillResponseDTO(savedBill);
    }
}
