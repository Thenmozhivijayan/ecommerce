package com.ecommerce.service;

import com.ecommerce.model.*;
import com.ecommerce.repository.*;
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
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private CartRepository cartRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private User testUser;
    private Product testProduct;
    private Cart testCart;
    private Order testOrder;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");

        testProduct = new Product();
        testProduct.setId(1L);
        testProduct.setName("Laptop");
        testProduct.setPrice(899.99);
        testProduct.setStock(50);

        testCart = new Cart();
        testCart.setId(1L);
        testCart.setUser(testUser);
        testCart.setProduct(testProduct);
        testCart.setQuantity(2);

        testOrder = new Order();
        testOrder.setId(1L);
        testOrder.setUser(testUser);
        testOrder.setTotalAmount(1799.98);
        testOrder.setStatus("PENDING");
    }

    @Test
    void testPlaceOrder_Success() {
        // Arrange
        List<Cart> cartItems = Arrays.asList(testCart);
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(cartRepository.findByUserId(1L)).thenReturn(cartItems);
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);
        when(productRepository.save(any(Product.class))).thenReturn(testProduct);
        doNothing().when(cartRepository).deleteByUserId(1L);

        // Act
        Order placedOrder = orderService.placeOrder(1L);

        // Assert
        assertNotNull(placedOrder);
        assertEquals("PENDING", placedOrder.getStatus());
        verify(orderRepository, times(1)).save(any(Order.class));
        verify(cartRepository, times(1)).deleteByUserId(1L);
    }

    @Test
    void testPlaceOrder_UserNotFound() {
        // Arrange
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.placeOrder(999L);
        });
        assertEquals("User not found", exception.getMessage());
    }

    @Test
    void testPlaceOrder_EmptyCart() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(cartRepository.findByUserId(1L)).thenReturn(Arrays.asList());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.placeOrder(1L);
        });
        assertEquals("Cart is empty", exception.getMessage());
    }

    @Test
    void testPlaceOrder_InsufficientStock() {
        // Arrange
        testProduct.setStock(1); // Less than cart quantity (2)
        List<Cart> cartItems = Arrays.asList(testCart);
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(cartRepository.findByUserId(1L)).thenReturn(cartItems);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.placeOrder(1L);
        });
        assertTrue(exception.getMessage().contains("Insufficient stock"));
    }

    @Test
    void testGetOrdersByUserId() {
        // Arrange
        List<Order> orders = Arrays.asList(testOrder);
        when(orderRepository.findByUserIdOrderByOrderDateDesc(1L)).thenReturn(orders);

        // Act
        List<Order> userOrders = orderService.getOrdersByUserId(1L);

        // Assert
        assertEquals(1, userOrders.size());
        assertEquals(1L, userOrders.get(0).getId());
    }

    @Test
    void testGetAllOrders() {
        // Arrange
        List<Order> orders = Arrays.asList(testOrder);
        when(orderRepository.findAll()).thenReturn(orders);

        // Act
        List<Order> allOrders = orderService.getAllOrders();

        // Assert
        assertEquals(1, allOrders.size());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void testGetOrderById_Found() {
        // Arrange
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        // Act
        Order foundOrder = orderService.getOrderById(1L);

        // Assert
        assertNotNull(foundOrder);
        assertEquals(1L, foundOrder.getId());
    }

    @Test
    void testGetOrderById_NotFound() {
        // Arrange
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(999L);
        });
        assertEquals("Order not found", exception.getMessage());
    }

    @Test
    void testUpdateOrderStatus_Success() {
        // Arrange
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

        // Act
        Order updatedOrder = orderService.updateOrderStatus(1L, "CONFIRMED");

        // Assert
        assertNotNull(updatedOrder);
        assertEquals("CONFIRMED", updatedOrder.getStatus());
        verify(orderRepository, times(1)).save(testOrder);
    }

    @Test
    void testUpdateOrderStatus_OrderNotFound() {
        // Arrange
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            orderService.updateOrderStatus(999L, "CONFIRMED");
        });
        assertEquals("Order not found", exception.getMessage());
    }
}
