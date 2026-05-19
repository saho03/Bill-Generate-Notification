package com.Harsh.Bill.Generate.Controller;

import com.Harsh.Bill.Generate.Dto.ResponseDto;
import com.Harsh.Bill.Generate.Model.Product;
import com.Harsh.Bill.Generate.Service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("stock")
public class StockController {

    @Autowired
    StockService stockService;

    @PostMapping("addProduct")
    public ResponseEntity<ResponseDto> addProduct(@RequestBody Product product){
           return stockService.addProduct(product);
    }
    @PostMapping("add-All-product")
    public ResponseEntity<ResponseDto> addAllProduct(@RequestBody List<Product> products){
        return stockService.addAllProduct(products);
    }
    @PutMapping("updateStock/{pid}")
    public ResponseEntity<ResponseDto> updateProduct(@RequestBody Product p, @PathVariable int pid){
        return stockService.updateStock(p,pid);
    }

}
