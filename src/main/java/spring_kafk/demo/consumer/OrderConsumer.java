package spring_kafk.demo.consumer;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {

    @KafkaListener(topics = "orders", groupId = "orders-group")
    public void consume(com.example.avro.Order order) {
        System.out.println("Order received:");
        System.out.println("ID: " + order.getOrderId());
        System.out.println("Amount: " + order.getAmount());
        System.out.println("CreatedAt: " + order.getCreatedAt());
    }
}
