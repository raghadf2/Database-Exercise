package com.example.amazondatabaseversion.Controller;

import com.example.amazondatabaseversion.Api.ApiResponse;
import com.example.amazondatabaseversion.Model.MerchantStock;
import com.example.amazondatabaseversion.Model.Product;
import com.example.amazondatabaseversion.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock stock){
        merchantStockService.addMerchantStock(stock);
        return ResponseEntity.status(200).body(new ApiResponse("MerchantStock added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable @Valid Integer id, @RequestBody MerchantStock stock){

        Boolean isUpdated = merchantStockService.updateMerchantStock(id, stock);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("MerchantStock updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("MerchantStock not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable Integer id){

        Boolean isDeleted = merchantStockService.deleteMerchantStock(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("MerchantStock deleted"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("MerchantStock not found"));
    }

    @PostMapping("/add/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable Integer productId,@PathVariable Integer merchantId, @PathVariable Integer amount) {

        Integer result = merchantStockService.addStock(productId, merchantId, amount);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Amount must be greater than 0"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }

        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }

        if (result == 4) {
            return ResponseEntity.status(200).body(new ApiResponse("Stock successfully updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Stock relation not found"));
    }

    @GetMapping("/merchant/{merchantId}")
    public ResponseEntity<?> getProductsByMerchant(@PathVariable Integer merchantId) {
        List<Product> result = merchantStockService.getProductsByMerchant(merchantId);

        if(result.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("No products found for this merchant"));
        }

        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/in-stock")
    public ResponseEntity<?> getProductsInStock() {
        List<Product> result = merchantStockService.getProductsInStock();

        if(result.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("No products in stock"));
        }

        return ResponseEntity.status(200).body(result);
    }

    @GetMapping("/merchants/{productId}")
    public ResponseEntity<?> getMerchantsByProduct(@PathVariable Integer productId) {
        List<Integer> result = merchantStockService.getMerchantsByProduct(productId);

        if(result.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("No merchants found for this product"));
        }

        return ResponseEntity.status(200).body(result);
    }

}
