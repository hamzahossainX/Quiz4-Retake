package bd.edu.seu.quiz_4_retake.Controller;


import bd.edu.seu.quiz_4_retake.Model.Order;
import bd.edu.seu.quiz_4_retake.Service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
//@CrossOrigin(origins = "*")
public class OrderController {
    private final OrderService orderService;


    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/all")
    public List<Order> AllOrder(){
        return orderService.AllOrder();
    }

    @PostMapping("/add")
    public Order CreateOrder(@RequestBody Order order){

        order.setLocalDateTime(LocalDateTime.now());

        return orderService.addOrder(order);
    }

    @PostMapping("/update/{id}")
    public Order update(@PathVariable String id,@RequestBody Order order){
        order.setId(id);
        order.setLocalDateTime(LocalDateTime.now());
        return orderService.update(order);
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable String id){
        orderService.delete(id);
        return "Delete Done Sui";
    }




}
