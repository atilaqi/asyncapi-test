package com.example.asyncapitest.api;

import com.example.asyncapitest.messaging.OrderCreated;
import com.example.asyncapitest.messaging.OrderProducer;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderProducer producer;

    public OrderController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String create(@Valid @RequestBody OrderCreated req) {
        producer.send(req);
        return "sent";
    }
}
