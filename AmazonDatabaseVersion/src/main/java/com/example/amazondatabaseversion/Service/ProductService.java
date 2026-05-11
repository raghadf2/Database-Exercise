package com.example.amazondatabaseversion.Service;

import com.example.amazondatabaseversion.Model.Product;
import com.example.amazondatabaseversion.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    //CRUD
    //--------
    public List<Product> getProducts(){
        return productRepository.findAll();
    }

    public void addProduct(Product product){
        productRepository.save(product);
    }

    public Boolean updateProduct(Integer id,Product product){

        Product oldProduct = productRepository.getById(id);

        if(oldProduct == null){
            return false;
        }

        oldProduct.setName(product.getName());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setCategoryId(product.getCategoryId());

        productRepository.save(oldProduct);
        return true;
    }

    public Boolean deleteProduct(Integer id){

        Product product = productRepository.getById(id);

        if(product == null){
            return false;
        }

        productRepository.delete(product);
        return true;
    }
    //--------


    //Extra EndPoints

    //1
    public Integer applyDiscount(Integer productId, Double percentage) {

        if (percentage <= 0) {
            return 1;
        }

        Product product = productRepository.getById(productId);

        if (product == null) {
            return 2;
        }

        double newPrice = product.getPrice() - (product.getPrice() * percentage / 100);
        product.setPrice(newPrice);

        productRepository.save(product);

        return 3;//success
    }

    //2
    public List<Product> getProductUnderPrice(Double price) {

        List<Product> products = productRepository.findAll();
        List<Product> result = new ArrayList<>();

        for (Product p : products) {
            if (p.getPrice() <= price) {
                result.add(p);
            }
        }

        return result;
    }

}
