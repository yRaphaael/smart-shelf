package victor.raphael.smartshelf.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import victor.raphael.smartshelf.dtos.CreateProductDto;
import victor.raphael.smartshelf.dtos.UpdateUserDto;
import victor.raphael.smartshelf.exceptions.ResourceNotFoundException;
import victor.raphael.smartshelf.models.ProductModel;
import victor.raphael.smartshelf.repositories.ProductRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {


    @Autowired
    ProductRepository productRepository;

    public ProductModel createProduct(CreateProductDto productDTO) {

        ProductModel productModel = new ProductModel();

        productModel.setName(productDTO.name());
        productModel.setDescription(productDTO.description());
        productModel.setPrice(productDTO.price());
        productModel.setQuantity(productDTO.quantity());
        productModel.setWeight(productDTO.weight());

        return productRepository.save(productModel);
    }

    public List<ProductModel> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<ProductModel> getProductById(UUID productId) {
        return productRepository.findById(productId);
    }

    @Transactional
    public ProductModel updateProduct(UUID productId, UpdateUserDto productDTO) {
        ProductModel existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + productId));

        if (productDTO.name() != null) {
            existingProduct.setName(productDTO.name());
        }
        if (productDTO.quantity() != null) {
            existingProduct.setQuantity(productDTO.quantity());
        }
        if (productDTO.description() != null) {
            existingProduct.setDescription(productDTO.description());
        }
        if (productDTO.weight() != null) {
            existingProduct.setWeight(productDTO.weight());
        }
        if (productDTO.price() != null) {
            existingProduct.setPrice(productDTO.price());
        }

        return productRepository.save(existingProduct);
    }


    @Transactional
    public void deleteProduct(UUID productId) {

        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found with id " + productId);
        }

        productRepository.deleteById(productId);
    }

}
