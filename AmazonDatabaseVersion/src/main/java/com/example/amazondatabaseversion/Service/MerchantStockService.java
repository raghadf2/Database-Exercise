package com.example.amazondatabaseversion.Service;

import com.example.amazondatabaseversion.Model.Merchant;
import com.example.amazondatabaseversion.Model.MerchantStock;
import com.example.amazondatabaseversion.Model.Product;
import com.example.amazondatabaseversion.Repository.MerchantRepository;
import com.example.amazondatabaseversion.Repository.MerchantStockRepository;
import com.example.amazondatabaseversion.Repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final MerchantRepository merchantRepository;
    private final ProductRepository productRepository;

    //CRUD
    //--------
    public List<MerchantStock> getMerchantStocks(){
        return merchantStockRepository.findAll();
    }

    public void addMerchantStock(MerchantStock stock){
        merchantStockRepository.save(stock);
    }

    public Boolean updateMerchantStock(Integer id, MerchantStock stock){

        MerchantStock oldStock = merchantStockRepository.getById(id);

        if(oldStock == null){
            return false;
        }

        oldStock.setProductId(stock.getProductId());
        oldStock.setMerchantId(stock.getMerchantId());
        oldStock.setStock(stock.getStock());

        merchantStockRepository.save(oldStock);
        return true;
    }

    public Boolean deleteMerchantStock(Integer id){

        MerchantStock stock = merchantStockRepository.getById(id);

        if(stock == null){
            return false;
        }

        merchantStockRepository.delete(stock);
        return true;
    }
    //--------

    //Add Stock-Minimum requirements
    public Integer addStock(Integer productId, Integer merchantId, Integer amount) {

        if (amount <= 0) {
            return 1;
        }

        Product product = productRepository.getById(productId);
        if (product == null) {
            return 2;//product not found
        }

        Merchant merchant = merchantRepository.getById(merchantId);
        if (merchant == null) {
            return 3;//merchant not found
        }

        List<MerchantStock> stocks = merchantStockRepository.findAll();

        for (MerchantStock ms : stocks) {

            if (ms.getProductId().equals(productId) && ms.getMerchantId().equals(merchantId)) {
                ms.setStock(ms.getStock() + amount);
                merchantStockRepository.save(ms);
                return 4;//updated existing stock
            }
        }

        return 5;//relation not found
    }

    //Extra EndPoints

    //3
    public List<Product> getProductsByMerchant(Integer merchantId) {

        List<MerchantStock> stocks = merchantStockRepository.findAll();
        List<Product> result = new ArrayList<>();

        for (MerchantStock ms : stocks) {
            if (ms.getMerchantId().equals(merchantId)) {
                Product p = productRepository.getById(ms.getProductId());

                if (p != null && !result.contains(p)) {
                    result.add(p);
                }
            }
        }

        return result;
    }

    //4
    public List<Product> getProductsInStock() {

        List<MerchantStock> stocks = merchantStockRepository.findAll();
        List<Product> result = new ArrayList<>();

        for (MerchantStock ms : stocks) {
            if (ms.getStock() >= 10) {
                Product p = productRepository.getById(ms.getProductId());

                if (p != null && !result.contains(p)) {
                    result.add(p);
                }
            }
        }

        return result;
    }

    //5
    public List<Integer> getMerchantsByProduct(Integer productId) {

        List<MerchantStock> stocks = merchantStockRepository.findAll();
        List<Integer> result = new ArrayList<>();

        for (MerchantStock ms : stocks) {

            if (ms.getProductId().equals(productId)) {
                if (!result.contains(ms.getMerchantId())) {
                    result.add(ms.getMerchantId());
                }
            }
        }

        return result;
    }


}

