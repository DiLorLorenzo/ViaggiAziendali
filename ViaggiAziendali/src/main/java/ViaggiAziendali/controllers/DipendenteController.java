package ViaggiAziendali.controllers;

import ViaggiAziendali.entities.Dipendente;
import ViaggiAziendali.payloads.DipendenteDTO;
import ViaggiAziendali.services.DipendenteService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dipendenti")
public class DipendenteController {

    private final DipendenteService dipendenteService;

    public DipendenteController(DipendenteService dipendenteService) {
        this.dipendenteService = dipendenteService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DipendenteDTO create(@Valid @RequestBody DipendenteDTO body) {

        Dipendente d = new Dipendente();
        d.setUsername(body.getUsername());
        d.setNome(body.getNome());
        d.setCognome(body.getCognome());
        d.setEmail(body.getEmail());

        Dipendente saved = dipendenteService.create(d);

        DipendenteDTO response = new DipendenteDTO();
        response.setId(saved.getId());
        response.setUsername(saved.getUsername());
        response.setNome(saved.getNome());
        response.setCognome(saved.getCognome());
        response.setEmail(saved.getEmail());
        response.setAvatarUrl(saved.getAvatarUrl());

        return response;
    }


    @GetMapping
    public Page<DipendenteDTO> getAll(@PageableDefault(size = 10) Pageable pageable) {
        return dipendenteService.findAll(pageable).map(d -> {
            DipendenteDTO dto = new DipendenteDTO();
            dto.setId(d.getId());
            dto.setUsername(d.getUsername());
            dto.setNome(d.getNome());
            dto.setCognome(d.getCognome());
            dto.setEmail(d.getEmail());
            dto.setAvatarUrl(d.getAvatarUrl());
            return dto;
        });
    }

    @GetMapping("/{id}")
    public DipendenteDTO getById(@PathVariable Long id) {
        Dipendente d = dipendenteService.findById(id);

        DipendenteDTO dto = new DipendenteDTO();
        dto.setId(d.getId());
        dto.setUsername(d.getUsername());
        dto.setNome(d.getNome());
        dto.setCognome(d.getCognome());
        dto.setEmail(d.getEmail());
        dto.setAvatarUrl(d.getAvatarUrl());

        return dto;
    }


    @PutMapping("/{id}")
    public DipendenteDTO update(@PathVariable Long id, @Valid @RequestBody DipendenteDTO body) {

        Dipendente updated = new Dipendente();
        updated.setUsername(body.getUsername());
        updated.setNome(body.getNome());
        updated.setCognome(body.getCognome());
        updated.setEmail(body.getEmail());

        Dipendente saved = dipendenteService.update(id, updated);

        DipendenteDTO response = new DipendenteDTO();
        response.setId(saved.getId());
        response.setUsername(saved.getUsername());
        response.setNome(saved.getNome());
        response.setCognome(saved.getCognome());
        response.setEmail(saved.getEmail());
        response.setAvatarUrl(saved.getAvatarUrl());

        return response;
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dipendenteService.delete(id);
    }
}
