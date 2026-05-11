package com.example.amazondatabaseversion.Controller;

import com.example.amazondatabaseversion.Api.ApiResponse;
import com.example.amazondatabaseversion.Model.Category;
import com.example.amazondatabaseversion.Model.User;
import com.example.amazondatabaseversion.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCategory(){
        return ResponseEntity.status(200).body(categoryService.getCategory());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        categoryService.addCategory(category);
        return ResponseEntity.status(200).body(new ApiResponse("Category successfully added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable @Valid Integer id,@RequestBody Category category,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        Boolean isUpdated = categoryService.updateCategory(id,category);

        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("Category successfully updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?>  deleteCategory(@PathVariable Integer id){

        Boolean isDeleted = categoryService.deleteCategory(id);

        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Category successfully deleted"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Category not found"));
    }
}
