package bd.edu.seu.quiz_4_retake.Repository;

import bd.edu.seu.quiz_4_retake.Model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Service;

@Service
public interface OrderRepository extends MongoRepository<Order,String> {
}
