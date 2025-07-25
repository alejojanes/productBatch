package com.sumiprint.productbatch.usecase;

import com.sumiprint.productbatch.model.sofsin.Product;

public interface ProductService {

    String sendProductToHubspot(Product product);

}
