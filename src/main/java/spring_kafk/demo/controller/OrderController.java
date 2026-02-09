package spring_kafk.demo.controller;


import org.springframework.web.bind.annotation.*;
import spring_kafk.demo.producer.OrderProducer;


@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String publishOrder() {

        com.example.avro.Order order = com.example.avro.Order.newBuilder()
                .setOrderId("ORD-101")
                .setAmount(1500.75)
                .setCreatedAt("2026-02-08")
                .build();

        producer.sendOrder(order);
        return "Order published";
    }
}
