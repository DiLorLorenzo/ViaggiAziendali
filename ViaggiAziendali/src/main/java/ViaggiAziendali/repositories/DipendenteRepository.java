package ViaggiAziendali.repositories;
import ViaggiAziendali.entities.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DipendenteRepository extends JpaRepository<Dipendente, Long> {

    Optional<Dipendente> findByUsername(String username);

    Optional<Dipendente> findByEmail(String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
