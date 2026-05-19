package com.Harsh.Bill.Generate.Repository;

import com.Harsh.Bill.Generate.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Integer> {
}
