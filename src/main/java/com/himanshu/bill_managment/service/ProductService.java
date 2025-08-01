package com.himanshu.bill_managment.service;

import com.himanshu.bill_managment.dto.MaterialUsageDTO;
import com.himanshu.bill_managment.dto.ProductDTO;
import com.himanshu.bill_managment.entity.Category;
import com.himanshu.bill_managment.entity.Material;
import com.himanshu.bill_managment.entity.Product;
import com.himanshu.bill_managment.entity.ProductMaterial;
import com.himanshu.bill_managment.repository.CategoryRepository;
import com.himanshu.bill_managment.repository.MaterialRepository;
import com.himanshu.bill_managment.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final MaterialRepository materialRepository;

    public ProductService(ProductRepository productRepository,
                          CategoryRepository categoryRepository,
                          MaterialRepository materialRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.materialRepository = materialRepository;
    }

    public Product createProduct(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());

        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);

        List<ProductMaterial> materialLinks = new ArrayList<>();

        for (MaterialUsageDTO usage : productDTO.getMaterialsUsed()) {
            Material material = materialRepository.findById(usage.getMaterialId())
                    .orElseThrow(() -> new RuntimeException("Material not found"));

            if (material.getQuantity() < usage.getQuantityUsed()) {
                throw new RuntimeException("Not enough quantity for material: " + material.getName());
            }

            // Reduce stock
            material.setQuantity(material.getQuantity() - usage.getQuantityUsed());

            ProductMaterial pm = new ProductMaterial();
            pm.setProduct(product);
            pm.setMaterial(material);
            pm.setQuantityUsed(usage.getQuantityUsed());

            materialLinks.add(pm);
        }

        product.setMaterialsUsed(materialLinks);
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
