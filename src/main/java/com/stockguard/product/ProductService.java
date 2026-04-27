package com.stockguard.product;

import com.stockguard.common.exception.ResourceNotFoundException;
import com.stockguard.product.ProductDtos.ProductRequest;
import com.stockguard.product.ProductDtos.ProductResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    @Transactional
    public ProductResponse create(ProductRequest request) {
        Product product = mapToEntity(request, new Product());
        return toResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        mapToEntity(request, product);
        return toResponse(productRepository.save(product));
    }

    @Transactional
    public void deactivate(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        product.setActive(false);
        productRepository.save(product);
    }

    public List<ProductResponse> list() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    private Product mapToEntity(ProductRequest request, Product product) {
        product.setSku(request.sku());
        product.setName(request.name());
        product.setCategory(request.category());
        product.setBrand(request.brand());
        product.setPrice(request.price());
        product.setWeight(request.weight());
        product.setReorderLevel(request.reorderLevel());
        return product;
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(), product.getSku(), product.getName(), product.getCategory(),
                product.getBrand(), product.getPrice(), product.getWeight(), product.getReorderLevel(),
                product.isActive());
    }
}
