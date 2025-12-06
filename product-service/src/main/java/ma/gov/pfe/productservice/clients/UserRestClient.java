package ma.gov.pfe.productservice.clients;

import ma.gov.pfe.productservice.dtos.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "user-service")
public interface UserRestClient {
    @GetMapping("/users/{id}")
    UserDto findUserById(@PathVariable("id") Long id);
    
    @GetMapping("/users")
    List<UserDto> findAllUsers();
}
