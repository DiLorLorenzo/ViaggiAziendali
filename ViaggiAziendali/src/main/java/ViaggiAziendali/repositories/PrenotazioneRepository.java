package ViaggiAziendali.repositories;

import ViaggiAziendali.entities.Prenotazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {

    List<Prenotazione> findByDipendenteId(Long dipendenteId);

    List<Prenotazione> findByViaggioId(Long viaggioId);

    //  Non si può prenotare più viaggi nella stessa data
    boolean existsByDipendenteIdAndViaggio_Data(Long dipendenteId, LocalDate data);

    // no doppia prenotazione sullo stesso viaggio
    boolean existsByDipendenteIdAndViaggioId(Long dipendenteId, Long viaggioId);
}
