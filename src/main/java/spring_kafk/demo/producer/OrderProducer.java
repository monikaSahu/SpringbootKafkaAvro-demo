package spring_kafk.demo.producer;


import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final KafkaTemplate<String, com.example.avro.Order> kafkaTemplate;

    public OrderProducer(KafkaTemplate<String, com.example.avro.Order> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(com.example.avro.Order order) {
        kafkaTemplate.send("orders", order.getOrderId().toString(), order);
        System.out.println("Order sent: " + order);
    }
}
