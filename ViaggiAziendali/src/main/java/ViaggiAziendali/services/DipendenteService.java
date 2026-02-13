package ViaggiAziendali.services;

import ViaggiAziendali.entities.Dipendente;
import ViaggiAziendali.exceptions.ConflictException;
import ViaggiAziendali.exceptions.NotFoundException;
import ViaggiAziendali.repositories.DipendenteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class DipendenteService {

    private final DipendenteRepository dipendenteRepository;

    public DipendenteService(DipendenteRepository dipendenteRepository) {
        this.dipendenteRepository = dipendenteRepository;
    }

    public Dipendente create(Dipendente dipendente) {

        if (dipendenteRepository.existsByUsername(dipendente.getUsername())) {
            throw new ConflictException("Username già esistente");
        }

        if (dipendenteRepository.existsByEmail(dipendente.getEmail())) {
            throw new ConflictException("Email già esistente");
        }

        return dipendenteRepository.save(dipendente);
    }

    public Dipendente findById(Long id) {
        return dipendenteRepository.findById(id)
                .orElseThrow(() ->
                        new NotFoundException("Dipendente non trovato con id " + id));
    }


    public Page<Dipendente> findAll(Pageable pageable) {
        return dipendenteRepository.findAll(pageable);
    }

    public Dipendente update(Long id, Dipendente updated) {
        Dipendente dipendente = findById(id);


        dipendente.setUsername(updated.getUsername());
        dipendente.setNome(updated.getNome());
        dipendente.setCognome(updated.getCognome());
        dipendente.setEmail(updated.getEmail());

        return dipendenteRepository.save(dipendente);
    }

    public void delete(Long id) {
        Dipendente dipendente = findById(id);
        dipendenteRepository.delete(dipendente);
    }

    public Dipendente aggiornaAvatar(Long id, String avatarUrl) {
        Dipendente dipendente = findById(id);
        dipendente.setAvatarUrl(avatarUrl);
        return dipendenteRepository.save(dipendente);
    }

}
