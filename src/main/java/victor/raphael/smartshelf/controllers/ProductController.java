package victor.raphael.smartshelf.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import victor.raphael.smartshelf.dtos.CreateProductDto;
import victor.raphael.smartshelf.dtos.UpdateUserDto;
import victor.raphael.smartshelf.models.ProductModel;
import victor.raphael.smartshelf.services.ProductService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {


    @Autowired
    private ProductService productService;


    @PostMapping
    public ResponseEntity<ProductModel> createProduct(@RequestBody @Valid CreateProductDto productRequestDTO) {

        ProductModel productModel = productService.createProduct(productRequestDTO);

        return new ResponseEntity<>(productModel, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ProductModel>> getAllProducts() {

        List<ProductModel> productModels = productService.getAllProducts();

        return ResponseEntity.ok(productModels);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductModel> getProductById(@PathVariable UUID productId) {

        var product = productService.getProductById(productId);

        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Void> updateProductById(@PathVariable UUID productId, @RequestBody UpdateUserDto updateUserDto) {

        productService.updateProduct(productId, updateUserDto);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable UUID productId) {

        productService.deleteProduct(productId);

        return ResponseEntity.noContent().build();
    }

}
