package ra.edu.service;

import ra.edu.model.dto.request.ProductRequestDto;
import ra.edu.model.entity.Product;

public interface ProductService {
    Product updateProduct(Long productId, ProductRequestDto requestDto);

    String deleteProduct(Long productId);
}