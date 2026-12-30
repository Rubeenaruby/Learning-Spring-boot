What is Feign Client in Spring Boot?

Feign Client is a declarative REST client provided by Spring Cloud OpenFeign. It helps one microservice communicate with another 
microservice without manually writing HTTP request code.

In simple words:

Instead of writing RestTemplate or RestClient code to call another service, you create a Java interface and annotate it with @FeignClient.

Feign automatically generates the implementation and handles the HTTP communication.

1. Real-world example: E-commerce project

Let's continue with our existing project.

We have two microservices:

Order Service – Port 8081

Payment Service – Port 8082

When a customer places an order, Order Service needs to communicate with Payment Service.

2. How to implement Feign Client

We will implement the same communication using our two Spring Boot projects.

Step 1: Add dependency

In the Order Service pom.xml, add Spring Cloud OpenFeign.

For example, if you use Spring Boot 3.5.x, use a compatible Spring Cloud release train such as 2025.0.x and import its BOM.
```
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-openfeign</artifactId>
</dependency>
```
Also add the Spring Cloud BOM under dependencyManagement to manage the compatible dependency version.

Step 2: Enable Feign Client

Open your main class:

OrderServiceApplication.java

Add @EnableFeignClients.
 
 ```
@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {
 
    public static void main(String[] args) {
        SpringApplication.run(
            OrderServiceApplication.class, args);
    }
}
 ```
 Why do we use @EnableFeignClients?
 
It tells Spring to scan for interfaces annotated with @FeignClient and create their implementations.

Step 3: Create PaymentClient interface
Create a package called client.
Inside it, create PaymentClient.java.
 ```
 @FeignClient(
    name = "payment-service",
    url = "http://localhost:8082"
)
public interface PaymentClient {
 
    @GetMapping("/payments/{orderId}")
    String getPayment(
        @PathVariable("orderId") Long orderId
    );
}
 ```
 @FeignClient Defines the remote microservice
 
name Identifies the Payment Service
url Specifies its base URL

@GetMapping Defines the HTTP GET endpoint

@PathVariable Passes the order ID

Important: We are writing only an interface. Feign creates the implementation automatically at runtime.

Step 4: Create OrderService

Now inject PaymentClient into the service layer.
 ```
 @Service
public class OrderService {
 
    private final PaymentClient paymentClient;
 
    public OrderService(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }
 
    public String placeOrder(Long orderId) {
 
        String paymentResponse =
                paymentClient.getPayment(orderId);
 
        return "Order placed successfully. "
                + paymentResponse;
    }
}
 ```
 Notice something important 

 we are caling:
 ```
 paymentClient.getPayment(orderId);
 ```
 We don't need to manually write:
 
HTTP URL construction

RestTemplate
RestClient
HTTP request execution
Feign handles the HTTP communication.

Step 5: Create OrderController
 ```
 @RestController
@RequestMapping("/orders")
public class OrderController {
 
    private final OrderService orderService;
 
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
 
    @GetMapping("/{orderId}")
    public String placeOrder(
            @PathVariable Long orderId) {
 
        return orderService.placeOrder(orderId);
    }
}
 ```
 Step 6: Run both applications
Start Payment Service on port 8082 and Order Service on port 8081.
Test using Postman:
 ```
 GET http://localhost:8081/orders/101
 ```
 Expected response:
 ```
 Order placed successfully.
Payment successful for order: 101
 ```
 3. Project structure after adding Feign Client

order-service

OrderServiceApplication.java

controller/

OrderController.java

service/

OrderService.java

client/

PaymentClient.java

entity/

Order.java

repository/

OrderRepository.java

dto/

application.properties

pom.xml


 payment-service
 
PaymentServiceApplication.java

controller/

PaymentController.java

service/

PaymentService.java

entity/

Payment.java

repository/

PaymentRepository.java

application.properties

pom.xml
 
