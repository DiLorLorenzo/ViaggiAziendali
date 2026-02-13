package ViaggiAziendali.payloads;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ViaggioDTO {

    private Long id;

    @NotEmpty(message = "Destinazione obbligatoria")
    private String destinazione;

    @NotNull(message = "Data obbligatoria")
    private LocalDate data;

    private boolean stato;
}
