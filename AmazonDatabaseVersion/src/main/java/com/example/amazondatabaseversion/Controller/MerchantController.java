package com.example.amazondatabaseversion.Controller;

import com.example.amazondatabaseversion.Api.ApiResponse;
import com.example.amazondatabaseversion.Model.Merchant;
import com.example.amazondatabaseversion.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchant(){
        return ResponseEntity.status(200).body(merchantService.getMerchant());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        merchantService.addMerchant(merchant);
        return ResponseEntity.status(200).body(new ApiResponse("Merchant successfully added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable @Valid Integer id,@RequestBody Merchant merchant,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        Boolean isUpdated = merchantService.updateMerchant(id,merchant);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant successfully updated"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Merchant not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable Integer id){

        Boolean isDeleted = merchantService.deleteMerchant(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant successfully deleted"));
        }

        return ResponseEntity.status(404).body(new ApiResponse("Merchant not found"));
    }
}
