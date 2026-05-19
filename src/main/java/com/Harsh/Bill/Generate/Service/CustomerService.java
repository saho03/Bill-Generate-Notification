package com.Harsh.Bill.Generate.Service;

import com.Harsh.Bill.Generate.Dto.ResponseDto;
import com.Harsh.Bill.Generate.Model.Customer;
import com.Harsh.Bill.Generate.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    CustomerRepository customerRepository;


    public ResponseEntity<ResponseDto> register(Customer customer){
        try {
            customerRepository.save(customer);
            return ResponseEntity.ok(new ResponseDto("Customer register successfully", true, customer));
        } catch (Exception e) {
            return ResponseEntity.ok(new ResponseDto("Customer not register", false, customer));
        }
    }
}
