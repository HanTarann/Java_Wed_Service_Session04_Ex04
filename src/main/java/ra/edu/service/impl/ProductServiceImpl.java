package ra.edu.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.ProductRequestDto;
import ra.edu.model.entity.Product;
import ra.edu.repository.ProductRepository;
import ra.edu.service.ProductService;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product updateProduct(Long productId, ProductRequestDto requestDto) {

        Product product = productRepository.findById(productId).orElse(null);

        if (product == null) {
            return null;
        }

        product.setProductName(requestDto.getProductName());
        product.setPrice(requestDto.getPrice());
        product.setStock(requestDto.getStock());

        return productRepository.save(product);
    }

    @Override
    public String deleteProduct(Long productId) {

        Product product = productRepository.findById(productId).orElse(null);

        if (product == null) {
            return "Không tìm thấy sản phẩm";
        }

        productRepository.delete(product);

        return "Xóa sản phẩm thành công";
    }
}