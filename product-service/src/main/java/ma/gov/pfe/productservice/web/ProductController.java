package ma.gov.pfe.productservice.web;

import ma.gov.pfe.productservice.clients.UserRestClient;
import ma.gov.pfe.productservice.dtos.UserDto;
import ma.gov.pfe.productservice.entities.Product;
import ma.gov.pfe.productservice.repositories.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final UserRestClient userRestClient; // Feign
    private final RestTemplate restTemplate; // RestTemplate

    public ProductController(ProductRepository productRepository, UserRestClient userRestClient,
            RestTemplate restTemplate) {
        this.productRepository = productRepository;
        this.userRestClient = userRestClient;
        this.restTemplate = restTemplate;
    }

    // 1. Using OpenFeign [TP6 Requirement]
    @GetMapping("/{id}/feign")
    @io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker(name = "user-service", fallbackMethod = "fallbackUser")
    public Product getProductFeign(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null && product.getUserId() != null) {
            UserDto userDto = userRestClient.findUserById(product.getUserId());
            product.setUser(userDto);
        }
        return product;
    }

    public Product fallbackUser(Long id, Exception e) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            product.setUser(new UserDto(0L, "Default User", "default", "default"));
        }
        return product;
    }

    // 2. Using RestTemplate [TP6 Requirement]
    @GetMapping("/{id}/rest")
    public Product getProductRest(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null && product.getUserId() != null) {
            // Note: 'user-service' is the application name in Eureka
            UserDto userDto = restTemplate.getForObject("http://user-service/users/" + product.getUserId(),
                    UserDto.class);
            product.setUser(userDto);
        }
        return product;
    }
}
