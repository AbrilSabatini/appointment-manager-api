package appointment_manager_api.appointment_manager_api.repository;

import appointment_manager_api.appointment_manager_api.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
