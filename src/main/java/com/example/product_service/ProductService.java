package com.example.product_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Product addProduct(ProductDTO dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());

        return productRepository.save(product);
    }

    public Product getProduct(Long id){
        return productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("product not found"));
    }

    public Product getProductByName(String name){
        return productRepository.findByProductName(name)
                .orElseThrow(()-> new RuntimeException("not found"));
    }

    public Product updateProduct(Long id, Long price , Long stock){
        Product prod= productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("not found"));

        prod.setPrice(price);
        prod.setStock(stock);
        return productRepository.save(prod);
    }

    public void deleteProduct(Long id){
        productRepository.deleteById(id);
    }
}
