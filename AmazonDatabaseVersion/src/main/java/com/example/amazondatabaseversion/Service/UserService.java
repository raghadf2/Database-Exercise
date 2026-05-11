package com.example.amazondatabaseversion.Service;

import com.example.amazondatabaseversion.Model.MerchantStock;
import com.example.amazondatabaseversion.Model.Product;
import com.example.amazondatabaseversion.Model.User;
import com.example.amazondatabaseversion.Repository.MerchantRepository;
import com.example.amazondatabaseversion.Repository.MerchantStockRepository;
import com.example.amazondatabaseversion.Repository.ProductRepository;
import com.example.amazondatabaseversion.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final MerchantRepository merchantRepository;
    private final ProductRepository productRepository;
    private final MerchantStockRepository merchantStockRepository;

    //CRUD
    //--------
    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUsers(User user){
        userRepository.save(user);
    }

    public Boolean updateUser(Integer id,User user){
        User oldUser = userRepository.getById(id);

        if(oldUser == null){
            return false;
        }

        oldUser.setUserName(user.getUserName());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());

        userRepository.save(oldUser);

        return true;

    }

    public Boolean deleteUser(Integer id){
        User user = userRepository.getById(id);

        if(user == null){
            return false;
        }

        userRepository.delete(user);
        return true;
    }
    //--------


    //Buy Product-Minimum requirements
    public Integer buyProduct(Integer userId, Integer merchantId, Integer productId) {

        User user = userRepository.getById(userId);

        if (user == null) {
            return 1; // user not found
        }

        Product product = productRepository.getById(productId);

        if (product == null) {
            return 2; // product not found
        }

        if (!merchantRepository.existsById(merchantId)) {
            return 3; // merchant not found
        }

        if (user.getBalance() < product.getPrice()) {
            return 4; // balance not enough
        }

        List<MerchantStock> merchantStocks = merchantStockRepository.findAll();

        MerchantStock stock = null;

        for (MerchantStock ms : merchantStocks) {

            if (ms.getMerchantId().equals(merchantId)&& ms.getProductId().equals(productId)) {
                stock = ms;
                break;
            }
        }

        if (stock == null || stock.getStock() <= 0) {
            return 5; // out of stock
        }

        stock.setStock(stock.getStock() - 1);
        merchantStockRepository.save(stock);

        user.setBalance(user.getBalance() - product.getPrice());
        userRepository.save(user);

        return 6; // success
    }

}
