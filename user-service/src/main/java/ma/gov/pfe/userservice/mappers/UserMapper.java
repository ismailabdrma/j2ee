package ma.gov.pfe.userservice.mappers;

import ma.gov.pfe.userservice.dtos.UserDto;
import ma.gov.pfe.userservice.entities.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity toEntity(UserDto userDto);
    UserDto toDto(UserEntity userEntity);
}
