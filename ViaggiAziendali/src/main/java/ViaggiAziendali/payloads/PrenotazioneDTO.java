package ViaggiAziendali.payloads;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class PrenotazioneDTO {

    private Long id;

    @NotNull(message = "dipendenteId obbligatorio")
    private Long dipendenteId;

    @NotNull(message = "viaggioId obbligatorio")
    private Long viaggioId;

    private String notePreferenze;

    private LocalDateTime dataRichiesta;
    private LocalDate dataViaggio;
}
