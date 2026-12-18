package in.ashokit.controller;

import in.ashokit.dto.ProductRequest;
import in.ashokit.dto.ProductResponse;
import in.ashokit.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
@RefreshScope
public class ProductController {

    private final ProductService productService ;

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public void createProduct(@RequestBody ProductRequest productRequest) {
        productService.createProduct(productRequest) ;
    }

    @GetMapping("/allProducts")
    public List<ProductResponse> fetchAllProducts() {
        return productService.fetchAll();
    }
}