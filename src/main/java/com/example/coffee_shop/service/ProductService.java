package com.example.coffee_shop.service;
import com.example.coffee_shop.repository.ProductRepository;
import com.example.coffee_shop.model.Product;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final  ProductRepository productRepository;
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllproduct(){
        return productRepository.findAll();
    }
    public Optional<Product> getProductById(Long id){
        return productRepository.findById(id);
    }
    public Product createProduct(Product product){
        return productRepository.save(product);
    }
    public Product updateProduct(Long id, Product productDetail){
        return productRepository.findById(id)
                .map(product -> {
                    product.setProductName(productDetail.getProductName());
                    product.setProductPrice(productDetail.getProductPrice());
                    return productRepository.save(product);
                })
                .orElseThrow(() -> new RuntimeException("Prodcut not found"));
    }
    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}
