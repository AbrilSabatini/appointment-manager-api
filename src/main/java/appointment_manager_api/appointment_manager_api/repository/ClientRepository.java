package appointment_manager_api.appointment_manager_api.repository;

import appointment_manager_api.appointment_manager_api.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}
