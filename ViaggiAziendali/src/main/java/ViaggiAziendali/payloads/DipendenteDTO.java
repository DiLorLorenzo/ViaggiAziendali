package ViaggiAziendali.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DipendenteDTO {

    private Long id;

    @NotEmpty(message = "Username obbligatorio")
    private String username;

    @NotEmpty(message = "Nome obbligatorio")
    private String nome;

    @NotEmpty(message = "Cognome obbligatorio")
    private String cognome;

    @NotEmpty(message = "Email obbligatoria")
    @Email(message = "Email non valida")
    private String email;

    private String avatarUrl;
}
