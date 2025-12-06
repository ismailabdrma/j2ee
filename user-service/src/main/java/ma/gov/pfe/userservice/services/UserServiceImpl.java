package ma.gov.pfe.userservice.services;

import lombok.AllArgsConstructor;
import ma.gov.pfe.userservice.dtos.UserDto;
import ma.gov.pfe.userservice.mappers.UserMapper;
import ma.gov.pfe.userservice.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {
    private UserRepository userRepository;
    private UserMapper userMapper;

    @Override
    public UserDto addUser(UserDto userDto) {
        return userMapper.toDto(userRepository.save(userMapper.toEntity(userDto)));
    }
    
    @Override
    public UserDto getUserById(Long id) {
        return userMapper.toDto(userRepository.findById(id).orElse(null));
    }
}
