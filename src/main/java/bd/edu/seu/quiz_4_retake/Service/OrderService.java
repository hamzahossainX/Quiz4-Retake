package bd.edu.seu.quiz_4_retake.Service;

import bd.edu.seu.quiz_4_retake.Model.Order;
import bd.edu.seu.quiz_4_retake.Repository.OrderRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    @CacheEvict(value = "orders", allEntries = true)
    public Order addOrder(Order order){
        return  orderRepository.save(order);
    }


    @CacheEvict(value = "orders", allEntries = true)
    public Order update(Order order){
        return orderRepository.save(order);
    }


    @Cacheable(value = "orders")
    public List<Order> AllOrder(){
        return orderRepository.findAll();
    }

    public Optional<Order> OrderById(String id){
        return orderRepository.findById(id);
    }


    @CacheEvict(value = "orders", allEntries = true)
    public void delete(String id){
        orderRepository.deleteById(id);
    }

    public Map<String, Object> Dashboard() {

        List<Order> allOrders = orderRepository.findAll();
        LocalDate today = LocalDate.now();

        int todayCount = 0;
        BigDecimal monthRevenue = BigDecimal.ZERO;
        int pendingCount = 0;


        for (Order order : allOrders) {


            if (order.getLocalDateTime() != null) {
                LocalDate orderDate = order.getLocalDateTime().toLocalDate();


                if (orderDate.equals(today)) {
                    todayCount++;
                }


                if (orderDate.getMonth() == today.getMonth() && orderDate.getYear() == today.getYear()) {
                    if (order.getPrice() != null) {
                        monthRevenue = monthRevenue.add(order.getPrice());
                    }
                }
            }


            if ("Pending".equalsIgnoreCase(order.getStatus())) {
                pendingCount++;
            }
        }


        Map<String, Object> stats = new HashMap<>();
        stats.put("todayOrders", todayCount);
        stats.put("monthRevenue", monthRevenue);
        stats.put("pendingOrders", pendingCount);

        return stats;

    }





}