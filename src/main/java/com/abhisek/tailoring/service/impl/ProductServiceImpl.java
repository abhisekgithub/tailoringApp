package com.abhisek.tailoring.service.impl;

import com.abhisek.tailoring.appExceptions.ProductNotFoundExeption;
import com.abhisek.tailoring.dto.request.CreateProductReqDto;
import com.abhisek.tailoring.dto.request.UpdateProductReqDto;
import com.abhisek.tailoring.model.Product;
import com.abhisek.tailoring.repository.ProductRepository;
import com.abhisek.tailoring.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service("productService")
public class ProductServiceImpl implements IProductService {


    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(CreateProductReqDto product) {
        Product dbProduct = Product.toProduct(product);
        return productRepository.save(dbProduct);
    }

    @Override
    public Product updateProduct(UpdateProductReqDto product, String productId) {
        return productRepository.findByProductId(productId)
                .map(dbProduct -> {
                    product.mapToDb(dbProduct);
                    return productRepository.save(dbProduct);
                })
                .orElseThrow(() -> new ProductNotFoundExeption( productId));
    }

    @Override
    public void deleteProduct(String productId){
        Optional<Product> productOpt = productRepository.findByProductId(productId);
        if(productOpt.isPresent()){
            productRepository.delete(productOpt.get());
            return;
        }
         throw  new ProductNotFoundExeption( productId);

    }
}
