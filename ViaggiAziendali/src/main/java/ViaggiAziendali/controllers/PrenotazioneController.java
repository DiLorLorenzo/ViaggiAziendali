package ViaggiAziendali.controllers;

import ViaggiAziendali.entities.Prenotazione;
import ViaggiAziendali.payloads.PrenotazioneDTO;
import ViaggiAziendali.services.PrenotazioneService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prenotazioni")
public class PrenotazioneController {

    private final PrenotazioneService prenotazioneService;

    public PrenotazioneController(PrenotazioneService prenotazioneService) {
        this.prenotazioneService = prenotazioneService;
    }


    @GetMapping
    public Page<PrenotazioneDTO> getAll(@PageableDefault(size = 10) Pageable pageable) {
        return prenotazioneService.findAll(pageable).map(p -> {
            PrenotazioneDTO dto = new PrenotazioneDTO();
            dto.setId(p.getId());
            dto.setDipendenteId(p.getDipendente().getId());
            dto.setViaggioId(p.getViaggio().getId());
            dto.setNotePreferenze(p.getNotePreferenze());
            dto.setDataRichiesta(p.getDataRichiesta());
            dto.setDataViaggio(p.getViaggio().getData());
            return dto;
        });
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrenotazioneDTO create(@Valid @RequestBody PrenotazioneDTO body) {

        Prenotazione saved = prenotazioneService.assegnaDipendenteAViaggio(
                body.getDipendenteId(),
                body.getViaggioId(),
                body.getNotePreferenze()
        );

        PrenotazioneDTO response = new PrenotazioneDTO();
        response.setId(saved.getId());
        response.setDipendenteId(saved.getDipendente().getId());
        response.setViaggioId(saved.getViaggio().getId());
        response.setNotePreferenze(saved.getNotePreferenze());
        response.setDataRichiesta(saved.getDataRichiesta());
        response.setDataViaggio(saved.getViaggio().getData());

        return response;
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        prenotazioneService.delete(id);
    }
}
