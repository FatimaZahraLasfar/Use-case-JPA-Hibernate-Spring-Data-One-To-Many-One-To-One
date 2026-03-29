package ma.enset.hospital.repositories;

import ma.enset.hospital.entities.Medecin;
import ma.enset.hospital.entities.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RendezVousRepository extends JpaRepository<RendezVous,String> {
}
