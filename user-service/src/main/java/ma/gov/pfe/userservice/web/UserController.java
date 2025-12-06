package ma.gov.pfe.userservice.web;

import lombok.AllArgsConstructor;
import ma.gov.pfe.userservice.dtos.UserDto;
import ma.gov.pfe.userservice.services.IUserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private IUserService userService;

    @GetMapping("/{id}")
    public UserDto getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public UserDto saveUser(@RequestBody UserDto userDto) {
        return userService.addUser(userDto);
    }
}
