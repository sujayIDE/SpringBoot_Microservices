package in.ashokit.service;

import in.ashokit.dto.ProductRequest;
import in.ashokit.dto.ProductResponse;
import in.ashokit.entity.Product;
import in.ashokit.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public void createProduct(ProductRequest productRequest)
    {
        Product product=new Product();
        product.setId(productRequest.getId());
        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());

        productRepository.save(product);
    }

    public List<ProductResponse> fetchAll()
    {
        List<Product> products = productRepository.findAll();
        return products.stream()
                .map(p -> mapToProductResponse(p))
                .collect(Collectors.toList());
    }

    private ProductResponse mapToProductResponse(Product product)
    {
        ProductResponse productResponse=new ProductResponse();
        productResponse.setId(product.getId());
        productResponse.setName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setPrice(product.getPrice());
        return productResponse;
    }
}
