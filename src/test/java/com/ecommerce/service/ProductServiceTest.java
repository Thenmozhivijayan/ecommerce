package com.ecommerce.service;

import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product testProduct;

    @BeforeEach
    void setUp() {
        testProduct = new Product();
        testProduct.setId(1L);
        testProduct.setName("Laptop");
        testProduct.setDescription("High-performance laptop");
        testProduct.setPrice(899.99);
        testProduct.setStock(50);
        testProduct.setCategory("Electronics");
    }

    @Test
    void testGetAllProducts() {
        // Arrange
        Product product2 = new Product();
        product2.setId(2L);
        product2.setName("Phone");
        List<Product> products = Arrays.asList(testProduct, product2);
        when(productRepository.findAll()).thenReturn(products);

        // Act
        List<Product> allProducts = productService.getAllProducts();

        // Assert
        assertEquals(2, allProducts.size());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    void testGetProductById_Found() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act
        Optional<Product> foundProduct = productService.getProductById(1L);

        // Assert
        assertTrue(foundProduct.isPresent());
        assertEquals("Laptop", foundProduct.get().getName());
    }

    @Test
    void testGetProductById_NotFound() {
        // Arrange
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Optional<Product> foundProduct = productService.getProductById(999L);

        // Assert
        assertFalse(foundProduct.isPresent());
    }

    @Test
    void testGetProductsByCategory() {
        // Arrange
        List<Product> electronics = Arrays.asList(testProduct);
        when(productRepository.findByCategory("Electronics")).thenReturn(electronics);

        // Act
        List<Product> products = productService.getProductsByCategory("Electronics");

        // Assert
        assertEquals(1, products.size());
        assertEquals("Electronics", products.get(0).getCategory());
    }

    @Test
    void testSearchProducts() {
        // Arrange
        List<Product> searchResults = Arrays.asList(testProduct);
        when(productRepository.findByNameContainingIgnoreCase("laptop")).thenReturn(searchResults);

        // Act
        List<Product> products = productService.searchProducts("laptop");

        // Assert
        assertEquals(1, products.size());
        assertEquals("Laptop", products.get(0).getName());
    }

    @Test
    void testAddProduct() {
        // Arrange
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);

        // Act
        Product savedProduct = productService.addProduct(testProduct);

        // Assert
        assertNotNull(savedProduct);
        assertEquals("Laptop", savedProduct.getName());
        verify(productRepository, times(1)).save(testProduct);
    }

    @Test
    void testUpdateProduct_Success() {
        // Arrange
        Product updatedDetails = new Product();
        updatedDetails.setName("Updated Laptop");
        updatedDetails.setPrice(799.99);
        updatedDetails.setStock(40);
        updatedDetails.setCategory("Electronics");
        updatedDetails.setDescription("Updated description");

        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);

        // Act
        Product updatedProduct = productService.updateProduct(1L, updatedDetails);

        // Assert
        assertNotNull(updatedProduct);
        assertEquals("Updated Laptop", updatedProduct.getName());
        verify(productRepository, times(1)).save(testProduct);
    }

    @Test
    void testUpdateProduct_NotFound() {
        // Arrange
        Product updatedDetails = new Product();
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productService.updateProduct(999L, updatedDetails);
        });
        assertEquals("Product not found", exception.getMessage());
    }

    @Test
    void testDeleteProduct() {
        // Arrange
        doNothing().when(productRepository).deleteById(1L);

        // Act
        productService.deleteProduct(1L);

        // Assert
        verify(productRepository, times(1)).deleteById(1L);
    }

    @Test
    void testIsProductAvailable_Available() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act
        boolean isAvailable = productService.isProductAvailable(1L, 10);

        // Assert
        assertTrue(isAvailable);
    }

    @Test
    void testIsProductAvailable_InsufficientStock() {
        // Arrange
        when(productRepository.findById(1L)).thenReturn(Optional.of(testProduct));

        // Act
        boolean isAvailable = productService.isProductAvailable(1L, 100);

        // Assert
        assertFalse(isAvailable);
    }

    @Test
    void testIsProductAvailable_ProductNotFound() {
        // Arrange
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        boolean isAvailable = productService.isProductAvailable(999L, 10);

        // Assert
        assertFalse(isAvailable);
    }
}
