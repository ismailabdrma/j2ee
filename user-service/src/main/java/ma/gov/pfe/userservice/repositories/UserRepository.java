package ma.gov.pfe.userservice.repositories;

import ma.gov.pfe.userservice.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
