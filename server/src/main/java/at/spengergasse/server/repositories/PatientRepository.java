package at.spengergasse.server.repositories;

import at.spengergasse.server.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {
}
