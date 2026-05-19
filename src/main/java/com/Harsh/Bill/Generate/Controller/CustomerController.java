package com.Harsh.Bill.Generate.Controller;

import com.Harsh.Bill.Generate.Dto.ResponseDto;
import com.Harsh.Bill.Generate.Model.Customer;
import com.Harsh.Bill.Generate.Service.CustomerService;
import com.Harsh.Bill.Generate.Service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("customer")
public class CustomerController {

    @Autowired
    StockService stockService;
    @Autowired
    CustomerService customerService;
    @PostMapping("register")
    public ResponseEntity<ResponseDto> register(@RequestBody Customer customer){
        return customerService.register(customer);
    }
    @PostMapping("Order/{cid}/{pid}/{quantity}")
    public  ResponseEntity<?> PlaceOrder(@PathVariable int cid,@PathVariable int pid,@PathVariable int quantity){
        return stockService.placeOrder(cid,pid,quantity);
    }
}
