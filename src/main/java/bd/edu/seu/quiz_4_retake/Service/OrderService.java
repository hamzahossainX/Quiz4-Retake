package bd.edu.seu.quiz_4_retake.Service;


import bd.edu.seu.quiz_4_retake.Model.Order;
import bd.edu.seu.quiz_4_retake.Repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order addOrder(Order order){
        return  orderRepository.save(order);
    }

    public Order update(Order order){
        return orderRepository.save(order);
    }

    public List<Order> AllOrder(){
        return orderRepository.findAll();
    }
    public Optional<Order> OrderById(String id){
        return orderRepository.findById(id);
    }
    public void delete(String id){
         orderRepository.deleteById(id);
    }

}
