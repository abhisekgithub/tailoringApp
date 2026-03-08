package com.abhisek.tailoring.service;

import com.abhisek.tailoring.dto.request.CreateProductReqDto;
import com.abhisek.tailoring.dto.request.UpdateProductReqDto;
import com.abhisek.tailoring.model.Product;

public interface IProductService {

    public Product createProduct(CreateProductReqDto product);
    public Product updateProduct(UpdateProductReqDto product, String productId);
    public void deleteProduct(String productId);
}
