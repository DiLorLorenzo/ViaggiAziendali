package ViaggiAziendali.services;
import ViaggiAziendali.entities.Viaggio;
import ViaggiAziendali.exceptions.NotFoundException;
import ViaggiAziendali.repositories.ViaggioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class ViaggioService {

    private final ViaggioRepository viaggioRepository;

    public ViaggioService(ViaggioRepository viaggioRepository) {
        this.viaggioRepository = viaggioRepository;
    }

    public Viaggio create(Viaggio viaggio) {
        viaggio.setStato(false);
        return viaggioRepository.save(viaggio);
    }

    public Viaggio findById(Long id) {
        return viaggioRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Viaggio non trovato con id " + id));
    }




    public Page<Viaggio> findAll(Pageable pageable) {
        return viaggioRepository.findAll(pageable);
    }

    public Viaggio update(Long id, Viaggio updated) {
        Viaggio viaggio = findById(id);

        viaggio.setDestinazione(updated.getDestinazione());
        viaggio.setData(updated.getData());

        return viaggioRepository.save(viaggio);
    }

    public void delete(Long id) {
        Viaggio viaggio = findById(id);
        viaggioRepository.delete(viaggio);
    }

    public Viaggio aggiornaStato(Long id, boolean stato) {
        Viaggio viaggio = findById(id);
        viaggio.setStato(stato);
        return viaggioRepository.save(viaggio);
    }
}
