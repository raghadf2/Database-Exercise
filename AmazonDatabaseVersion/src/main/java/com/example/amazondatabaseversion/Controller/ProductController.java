package com.example.amazondatabaseversion.Controller;

import com.example.amazondatabaseversion.Api.ApiResponse;
import com.example.amazondatabaseversion.Model.Product;
import com.example.amazondatabaseversion.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product){
        productService.addProduct(product);
        return ResponseEntity.status(200).body(new ApiResponse("Product added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable @Valid Integer id, @RequestBody Product product){

        Boolean isUpdated = productService.updateProduct(id, product);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Product updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Product not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Integer id){

        Boolean isDeleted = productService.deleteProduct(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Product deleted"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Product not found"));
    }

    @PutMapping("/discount/{productId}/{percentage}")
    public ResponseEntity<?> applyDiscount(@PathVariable Integer productId, @PathVariable Double percentage) {

        Integer result = productService.applyDiscount(productId, percentage);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Percentage must be > 0"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Discount applied successfully"));
    }

    @GetMapping("/under-price/{price}")
    public ResponseEntity<?> getProductUnderPrice(@PathVariable Double price) {
        List<Product> result = productService.getProductUnderPrice(price);

        if(result.isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("Product not found"));
        }

        return ResponseEntity.status(200).body(result);
    }
}
