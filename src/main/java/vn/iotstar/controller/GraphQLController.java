package vn.iotstar.controller;

import java.util.List;
import org.springframework.data.domain.*;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import lombok.RequiredArgsConstructor;
import vn.iotstar.dto.*;
import vn.iotstar.entity.*;
import vn.iotstar.repository.*;

@Controller
@RequiredArgsConstructor
public class GraphQLController {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    // ================== HOME QUERIES ==================

    @QueryMapping
    public List<Product> productsSortedByPriceAsc() {
        return productRepository.findAllByOrderByPriceAsc();
    }

    @QueryMapping
    public List<Product> productsByCategory(@Argument Long categoryId) {
        return productRepository.findByCategoryIdOrderByPriceAsc(categoryId);
    }

    // ================== CATEGORY QUERIES & MUTATIONS ==================

    @QueryMapping
    public List<Category> allCategories() {
        return categoryRepository.findAll(Sort.by("id").descending());
    }

    @QueryMapping
    public Category categoryById(@Argument Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @QueryMapping
    public CategoryPage categoriesPage(@Argument String keyword,
                                       @Argument Integer page,
                                       @Argument Integer size) {
        int p = (page != null && page >= 0) ? page : 0;
        int s = (size != null && size > 0) ? size : 5;
        Pageable pageable = PageRequest.of(p, s, Sort.by("id").descending());
        Page<Category> result = (keyword == null || keyword.isBlank())
                ? categoryRepository.findAll(pageable)
                : categoryRepository.findByNameContainingIgnoreCase(keyword.trim(), pageable);
        return new CategoryPage(result.getContent(), result.getTotalPages(),
                result.getTotalElements(), result.getNumber(), result.getSize());
    }

    @MutationMapping
    public Category createCategory(@Argument CategoryInput input) {
        Category c = new Category();
        c.setName(input.getName());
        c.setImages(input.getImages());
        return categoryRepository.save(c);
    }

    @MutationMapping
    public Category updateCategory(@Argument Long id, @Argument CategoryInput input) {
        Category c = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Category: " + id));
        c.setName(input.getName());
        c.setImages(input.getImages());
        return categoryRepository.save(c);
    }

    @MutationMapping
    public Boolean deleteCategory(@Argument Long id) {
        if (!categoryRepository.existsById(id)) return false;
        categoryRepository.deleteById(id);
        return true;
    }

    // ================== PRODUCT QUERIES & MUTATIONS ==================

    @QueryMapping
    public Product productById(@Argument Long id) {
        return productRepository.findById(id).orElse(null);
    }

    @QueryMapping
    public ProductPage productsPage(@Argument String keyword,
                                    @Argument Integer page,
                                    @Argument Integer size) {
        int p = (page != null && page >= 0) ? page : 0;
        int s = (size != null && size > 0) ? size : 5;
        Pageable pageable = PageRequest.of(p, s, Sort.by("id").descending());
        Page<Product> result = (keyword == null || keyword.isBlank())
                ? productRepository.findAll(pageable)
                : productRepository.findByTitleContainingIgnoreCase(keyword.trim(), pageable);
        return new ProductPage(result.getContent(), result.getTotalPages(),
                result.getTotalElements(), result.getNumber(), result.getSize());
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput input) {
        Category category = categoryRepository.findById(input.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Category: " + input.getCategoryId()));
        Product p = new Product();
        p.setTitle(input.getTitle());
        p.setQuantity(input.getQuantity());
        p.setDescription(input.getDescription());
        p.setPrice(input.getPrice());
        p.setImages(input.getImages());
        p.setCategory(category);
        return productRepository.save(p);
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument ProductInput input) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Product: " + id));
        Category category = categoryRepository.findById(input.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Category: " + input.getCategoryId()));
        p.setTitle(input.getTitle());
        p.setQuantity(input.getQuantity());
        p.setDescription(input.getDescription());
        p.setPrice(input.getPrice());
        p.setImages(input.getImages());
        p.setCategory(category);
        return productRepository.save(p);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id) {
        if (!productRepository.existsById(id)) return false;
        productRepository.deleteById(id);
        return true;
    }
}