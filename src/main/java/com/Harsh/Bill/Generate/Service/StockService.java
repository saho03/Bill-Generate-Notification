package com.Harsh.Bill.Generate.Service;

import com.Harsh.Bill.Generate.Dto.ResponseDto;
import com.Harsh.Bill.Generate.Dto.ThreshHoldDTO;
import com.Harsh.Bill.Generate.Model.Bill;
import com.Harsh.Bill.Generate.Model.Customer;
import com.Harsh.Bill.Generate.Model.Product;
import com.Harsh.Bill.Generate.Repository.BillRepository;
import com.Harsh.Bill.Generate.Repository.CustomerRepository;
import com.Harsh.Bill.Generate.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

@Service
public class StockService {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    BillRepository billRepository;

    @Autowired
    WhatsappService whatsappService;

    @Autowired
    SmsService smsService;

    @Autowired
    EmailService emailService;
    public ResponseEntity<ResponseDto> addProduct(Product product) {
        try {
            productRepository.save(product);
            return ResponseEntity.ok(new ResponseDto("Product Add successfully", true, product));
        } catch (Exception e) {
            return ResponseEntity.ok(new ResponseDto("Product not Add", false, product));
        }
    }


    public ResponseEntity<ResponseDto> addAllProduct(List<Product> products){
        try {
        productRepository.saveAll(products);
        return ResponseEntity.ok(new ResponseDto("Product Add successfully",true,products));
    } catch (Exception e) {
        return ResponseEntity.ok(new ResponseDto("Product not Add",false,products));
    }
    }

    public ResponseEntity<ResponseDto> updateStock(Product p, int id) {
        Product curr= productRepository.findById(id).orElse(null);
        if(curr==null){
            return ResponseEntity.ok(new ResponseDto("Product not found",false,null));
        }
        if (p.getStock()<0){
            return ResponseEntity.ok(new ResponseDto("Negative not Allowed",false,null));
        }if (p.getPrice()<0){
            return ResponseEntity.ok(new ResponseDto("Negative not Allowed",false,null));
        }
        if (p.getGst()>100) {
            return ResponseEntity.ok(new ResponseDto("Gst must be under 100",false,null));
        }
        curr.setStock(curr.getStock()+p.getStock());
        curr.setGst(p.getGst());
        curr.setpName(p.getpName());
        curr.setPrice(p.getPrice());
        curr.setThreshold(p.getThreshold());
        productRepository.save(curr);
        return ResponseEntity.ok(new ResponseDto("Update Successful",true,curr));
    }

    public ResponseEntity<?> placeOrder(int cid,int pid,int quantity){
        Customer curCustomer= customerRepository.findById(cid).orElse(null);
        Product curProduct= productRepository.findById(pid).orElse(null);
        if(curCustomer==null){
            return ResponseEntity.ok(new ResponseDto("Customer not Found",false,null));
        }
        if(curProduct==null){
            return ResponseEntity.ok(new ResponseDto("Product not found",false,null));
        }
        if(curProduct.getStock()<quantity){
            return ResponseEntity.ok(new ResponseDto("Not enough stock",false, null));
        }
        boolean paymentSuccess= Math.random()<0.8;
        Bill bill = new Bill();
        bill.setCustomerId(curCustomer.getCid());
        bill.setCustomerName(curCustomer.getName());
        bill.setMobileNo(curCustomer.getMobileNo());
        bill.setProductId(curProduct.getPid());
        bill.setProductName(curProduct.getpName());
        bill.setProductPrice(curProduct.getPrice());
        bill.setQuantity(quantity);
        bill.setGst(curProduct.getGst());
        int gstAmount = (curProduct.getPrice()*curProduct.getGst()) / 100;
        int total = curProduct.getPrice()+gstAmount* quantity;
        bill.setTotalAmount(total);

        if(!paymentSuccess){
            bill.setPaymentStatus("FAILED");
            bill.setOrderStatus("Order Cancelled");
            //failed msg
            String curNo= String.valueOf(curCustomer.getMobileNo());

            smsService.sendMsg("+91"+curNo,
            "Payment Failed! \n Your order for "+ curProduct.getpName()+" Order failed");

            return ResponseEntity.ok(new ThreshHoldDTO(bill,"Order Failed"));
        }
        curProduct.setStock(curProduct.getStock()-quantity);
        productRepository.save(curProduct);

        bill.setPaymentStatus("SUCCESS");
        bill.setOrderStatus("Order Placed");
        billRepository.save(bill);
        String billMessage =
                "🧾 *Order Bill*\n\n" +
                        "Customer: " + curCustomer.getName() + "\n" +
                        "Product: " + curProduct.getpName() + "\n" +
                        "Price: ₹" + curProduct.getPrice() + "\n" +
                        "GST: " + curProduct.getGst() + "%\n" +
                        "Quantity: " + quantity + "\n" +
                        "------------------------\n" +
                        "Total: *₹" + total + "*\n\n" +
                        "Status: ✔ Payment Successful";

        // msg
        String curNo= String.valueOf(curCustomer.getMobileNo());
        whatsappService.sendWhatsappMsg("whatsapp:+91"+curNo,
                billMessage);

        smsService.sendMsg("+91"+curNo,
                "Payment successful \n Your order for "+ curProduct.getpName()+" Order placed");


        String message=null;
        if(curProduct.getStock()<curProduct.getThreshold()) {
            message = curProduct.getpName() + " stock is below threshold! Please restock soon.";
            smsService.sendMsg("+91" + curNo,
                    "Alert  \n add more stock " + curProduct.getpName());

        }
        return ResponseEntity.ok(new ThreshHoldDTO(bill,message));
    }
    public File generateCSV() {
        try {
            String path = "reports" +
                    File.separator + "stock_report" + ".csv";

            File file = new File(path);
            List<Product> list = productRepository.findAll();

            FileWriter writer = new FileWriter(file);
            writer.write("Product ID,Name,Price,GST,Stock,Threshold\n");

            for (Product p : list) {
                writer.write(
                        p.getPid() + "," +
                                p.getpName() + "," +
                                p.getPrice() + "," +
                                p.getGst() + "," +
                                p.getStock() + "," +
                                p.getThreshold() + "\n"
                );
            }

            writer.close();

            if (emailService != null) {
                emailService.sendEmail(file);
            }
            emailService.sendEmail(file);

            return file;
        } catch (Exception e) {
            throw new RuntimeException("Failed to create/send CSV: " + e.getMessage());
        }
    }
}
