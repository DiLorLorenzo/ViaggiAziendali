package ViaggiAziendali.controllers;

import ViaggiAziendali.entities.Viaggio;
import ViaggiAziendali.payloads.ViaggioDTO;
import ViaggiAziendali.services.ViaggioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/viaggi")
public class ViaggioController {

    private final ViaggioService viaggioService;

    public ViaggioController(ViaggioService viaggioService) {
        this.viaggioService = viaggioService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ViaggioDTO create(@Valid @RequestBody ViaggioDTO body) {

        Viaggio v = new Viaggio();
        v.setDestinazione(body.getDestinazione());
        v.setData(body.getData());

        Viaggio saved = viaggioService.create(v);

        ViaggioDTO response = new ViaggioDTO();
        response.setId(saved.getId());
        response.setDestinazione(saved.getDestinazione());
        response.setData(saved.getData());
        response.setStato(saved.isStato());

        return response;
    }


    @GetMapping
    public Page<ViaggioDTO> getAll(@PageableDefault(size = 10) Pageable pageable) {
        return viaggioService.findAll(pageable).map(v -> {
            ViaggioDTO dto = new ViaggioDTO();
            dto.setId(v.getId());
            dto.setDestinazione(v.getDestinazione());
            dto.setData(v.getData());
            dto.setStato(v.isStato());
            return dto;
        });
    }


    @GetMapping("/{id}")
    public ViaggioDTO getById(@PathVariable Long id) {
        Viaggio v = viaggioService.findById(id);

        ViaggioDTO dto = new ViaggioDTO();
        dto.setId(v.getId());
        dto.setDestinazione(v.getDestinazione());
        dto.setData(v.getData());
        dto.setStato(v.isStato());

        return dto;
    }


    @PutMapping("/{id}")
    public ViaggioDTO update(@PathVariable Long id, @Valid @RequestBody ViaggioDTO body) {

        Viaggio updated = new Viaggio();
        updated.setDestinazione(body.getDestinazione());
        updated.setData(body.getData());

        Viaggio saved = viaggioService.update(id, updated);

        ViaggioDTO response = new ViaggioDTO();
        response.setId(saved.getId());
        response.setDestinazione(saved.getDestinazione());
        response.setData(saved.getData());
        response.setStato(saved.isStato());

        return response;
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        viaggioService.delete(id);
    }


    @PatchMapping("/{id}/stato")
    public ViaggioDTO updateStato(@PathVariable Long id, @RequestParam boolean stato) {
        Viaggio saved = viaggioService.aggiornaStato(id, stato);

        ViaggioDTO dto = new ViaggioDTO();
        dto.setId(saved.getId());
        dto.setDestinazione(saved.getDestinazione());
        dto.setData(saved.getData());
        dto.setStato(saved.isStato());

        return dto;
    }
}
