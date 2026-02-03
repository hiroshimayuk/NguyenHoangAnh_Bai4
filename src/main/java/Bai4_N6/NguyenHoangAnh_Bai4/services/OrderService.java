package Bai4_N6.NguyenHoangAnh_Bai4.services;

import Bai4_N6.NguyenHoangAnh_Bai4.daos.Cart;
import Bai4_N6.NguyenHoangAnh_Bai4.daos.Item;
import Bai4_N6.NguyenHoangAnh_Bai4.entities.Order;
import Bai4_N6.NguyenHoangAnh_Bai4.entities.OrderDetail;
import Bai4_N6.NguyenHoangAnh_Bai4.entities.User;
import Bai4_N6.NguyenHoangAnh_Bai4.repositories.IOrderRepository;
import Bai4_N6.NguyenHoangAnh_Bai4.repositories.IOrderDetailRepository;
import Bai4_N6.NguyenHoangAnh_Bai4.repositories.IBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {
    private final IOrderRepository orderRepository;
    private final IOrderDetailRepository orderDetailRepository;
    private final IBookRepository bookRepository;
    private final EntityManager entityManager;
    
    public Order createOrder(Cart cart, User user) {
        Order order = Order.builder()
                .orderDate(LocalDateTime.now())
                .totalPrice(cart.getCartItems().stream()
                        .mapToDouble(item -> item.getPrice() * item.getQuantity())
                        .sum())
                .user(user)
                .build();
        
        Order savedOrder = orderRepository.save(order);
        
        for (Item item : cart.getCartItems()) {
            var book = bookRepository.findById(item.getBookId()).orElse(null);
            OrderDetail detail = OrderDetail.builder()
                    .book(book)
                    .bookName(item.getBookName())
                    .quantity(item.getQuantity())
                    .price(item.getPrice())
                    .order(savedOrder)
                    .build();
            orderDetailRepository.save(detail);
        }
        
        // Refresh order để load lại orderDetails từ database
        entityManager.refresh(savedOrder);
        return savedOrder;
    }
    
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
