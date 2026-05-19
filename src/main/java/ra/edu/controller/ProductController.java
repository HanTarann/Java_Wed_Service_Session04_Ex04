package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.ProductRequestDto;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Product;
import ra.edu.service.ProductService;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PutMapping("/{productId}")
    public ApiDataResponse<?> updateProduct(@PathVariable Long productId, @RequestBody ProductRequestDto requestDto) {
        Product product = productService.updateProduct(productId, requestDto);

        if (product == null) {
            return new ApiDataResponse<>(
                    false,
                    "Không tìm thấy sản phẩm",
                    null,
                    HttpStatus.NOT_FOUND
            );
        }

        return new ApiDataResponse<>(
                true,
                "Cập nhật sản phẩm thành công",
                product,
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{productId}")
    public ApiDataResponse<?> deleteProduct(@PathVariable Long productId) {
        String result = productService.deleteProduct(productId);

        if (result.equals("Không tìm thấy sản phẩm")) {
            return new ApiDataResponse<>(
                    false,
                    result,
                    null,
                    HttpStatus.NOT_FOUND
            );
        }

        return new ApiDataResponse<>(
                true,
                result,
                null,
                HttpStatus.OK
        );
    }
}