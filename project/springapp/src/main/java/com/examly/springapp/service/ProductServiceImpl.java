package com.examly.springapp.service;
import java.util.List;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements  ProductService {
    
   private final ProductRepo productRepo;

   public ProductServiceImpl(ProductRepo productRepo){
    this.productRepo=productRepo;
   }

    @Override
    public Product addProduct(Product product){
        // product.setProductId(1L);
        // products.clear();
        // products.add(product);
        // return product;
        return productRepo.save(product);
    }
    @Override
    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }
    @Override 
    public Product getProductById(int id){
        // return products.get(0);
        return productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found with id: "+id));
    }

    @Override
    public Product updateProduct(int id,Product product){
        // product.setProductId(id);
        // products.set(0,product);
        // return product;
        Product existing=productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found with id: "+ id));
        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStockQuantity(product.getStockQuantity());
        return productRepo.save(existing);
    }

    @Override
    public List<Product> getProductsByName(String name){
            return productRepo.findByProductName(name);
    }
    @Override
    public List<Product> getProductsByCategoryName(String categoryName){
        return productRepo.findByCategoryName(categoryName);
    }

}
