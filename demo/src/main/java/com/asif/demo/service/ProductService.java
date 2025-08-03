package com.asif.demo.service;

import com.asif.demo.model.Product;
import com.asif.demo.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public void addProduct(Product product, MultipartFile image) throws IOException {
        // Convert the image to a byte array
        byte[] imageData = image.getBytes();

        // Set the image data and its properties on the product
        product.setImageData(imageData);
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());

        // Save the product to the database
        repo.save(product);
    }

    public Product getProductById(int id) {
        return repo.getReferenceById(id);
    }
}
