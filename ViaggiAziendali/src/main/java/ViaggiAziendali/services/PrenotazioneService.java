package ViaggiAziendali.services;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ViaggiAziendali.entities.Dipendente;
import ViaggiAziendali.entities.Prenotazione;
import ViaggiAziendali.entities.Viaggio;
import ViaggiAziendali.exceptions.ConflictException;
import ViaggiAziendali.exceptions.NotFoundException;
import ViaggiAziendali.repositories.DipendenteRepository;
import ViaggiAziendali.repositories.PrenotazioneRepository;
import ViaggiAziendali.repositories.ViaggioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PrenotazioneService {

    private final PrenotazioneRepository prenotazioneRepository;
    private final DipendenteRepository dipendenteRepository;
    private final ViaggioRepository viaggioRepository;

    public PrenotazioneService(
            PrenotazioneRepository prenotazioneRepository,
            DipendenteRepository dipendenteRepository,
            ViaggioRepository viaggioRepository
    ) {
        this.prenotazioneRepository = prenotazioneRepository;
        this.dipendenteRepository = dipendenteRepository;
        this.viaggioRepository = viaggioRepository;
    }

    public Prenotazione assegnaDipendenteAViaggio(
            Long dipendenteId,
            Long viaggioId,
            String notePreferenze
    ) {
        Dipendente dipendente = dipendenteRepository.findById(dipendenteId)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Dipendente con id " + dipendenteId + " non trovato"
                        ));

        Viaggio viaggio = viaggioRepository.findById(viaggioId)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Viaggio con id " + viaggioId + " non trovato"
                        ));


        if (viaggio.isStato()) {
            throw new ConflictException("Il viaggio è già completato");
        }


        if (prenotazioneRepository.existsByDipendenteIdAndViaggio_Data(
                dipendenteId,
                viaggio.getData()
        )) {
            throw new ConflictException(
                    "Dipendente già in viaggio nella data " + viaggio.getData()
            );
        }

        Prenotazione prenotazione = new Prenotazione();
        prenotazione.setDipendente(dipendente);
        prenotazione.setViaggio(viaggio);
        prenotazione.setNotePreferenze(notePreferenze);
        prenotazione.setDataRichiesta(LocalDateTime.now());

        return prenotazioneRepository.save(prenotazione);
    }


    public Page<Prenotazione> findAll(Pageable pageable) {
        return prenotazioneRepository.findAll(pageable);
    }

    public void delete(Long id) {
        Prenotazione prenotazione = prenotazioneRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Prenotazione con id " + id + " non trovata"));
        prenotazioneRepository.delete(prenotazione);
    }
}
