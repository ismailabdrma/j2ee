package ma.gov.pfe.userservice.services;

import ma.gov.pfe.userservice.dtos.UserDto;

public interface IUserService {
    UserDto addUser(UserDto userDto);
    UserDto getUserById(Long id);
}
