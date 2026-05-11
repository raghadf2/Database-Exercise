package com.example.amazondatabaseversion.Controller;

import com.example.amazondatabaseversion.Api.ApiResponse;
import com.example.amazondatabaseversion.Model.User;
import com.example.amazondatabaseversion.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUsers(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        userService.addUsers(user);
        return ResponseEntity.status(200).body(new ApiResponse("User successfully added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable @Valid Integer id,@RequestBody User user,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        Boolean isUpdated = userService.updateUser(id,user);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("User successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>  deleteUser(@PathVariable Integer id){

        Boolean isDeleted = userService.deleteUser(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("User successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("User not found"));
    }

    @PostMapping("/buy/{userId}/{merchantId}/{productId}")
    public ResponseEntity<?> buyProduct(@PathVariable Integer userId,@PathVariable Integer merchantId,@PathVariable Integer productId) {

        Integer result = userService.buyProduct(userId, merchantId, productId);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }

        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }

        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }

        if (result == 4) {
            return ResponseEntity.status(400).body(new ApiResponse("Balance not enough"));
        }

        if (result == 5) {
            return ResponseEntity.status(400).body(new ApiResponse("Out of stock"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Purchase successful"));

    }
}
