package appointment_manager_api.appointment_manager_api.repository;

import appointment_manager_api.appointment_manager_api.domain.Professional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessionalRepository extends JpaRepository<Professional, Long> {
}
