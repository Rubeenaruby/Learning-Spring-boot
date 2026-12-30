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
 
