package ma.enset.hospital.repositories;

import ma.enset.hospital.entities.Consultation;
import ma.enset.hospital.entities.Medecin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation,Long> {
}
