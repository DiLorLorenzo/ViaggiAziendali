package ViaggiAziendali.repositories;

import ViaggiAziendali.entities.Viaggio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ViaggioRepository extends JpaRepository<Viaggio, Long> {

    List<Viaggio> findByData(LocalDate data);

    List<Viaggio> findByStato(boolean stato);


}
