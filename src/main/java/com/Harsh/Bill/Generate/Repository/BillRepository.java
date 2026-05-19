package com.Harsh.Bill.Generate.Repository;

import com.Harsh.Bill.Generate.Model.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill,Integer> {

}
