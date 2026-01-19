package bd.edu.seu.quiz_4_retake.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Orders")
public class Order {
    @Id

    private String id;
    private String customerName;
    private Integer Quantity;
    private BigDecimal price;
    private String status;
    private LocalDateTime localDateTime;

}
