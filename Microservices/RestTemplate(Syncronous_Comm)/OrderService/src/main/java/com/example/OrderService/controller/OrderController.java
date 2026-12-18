package com.example.OrderService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private  final RestTemplate restTemplate;

     // red underline on the RestTemplate means:
    //Deprecated: Spring recommends avoiding RestTemplate in new projects.
    //Marked for removal: It may be removed in a future Spring Framework version.
    //Not necessarily an error: Your code can still work, but IntelliJ warns you.

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    @GetMapping("/{orderId}")
    public String placeOrder(@PathVariable Long orderId){
        String url="http://localhost:8080/payments/"+ orderId;

        String response=restTemplate.getForObject(url,
                String.class);
        return  "Order Placed Successfully" + response;
    }
}
