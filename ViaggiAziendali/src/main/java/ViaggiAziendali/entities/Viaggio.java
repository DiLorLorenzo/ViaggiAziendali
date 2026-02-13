package ViaggiAziendali.entities;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "viaggi")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Viaggio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String destinazione;

    @Column(nullable = false)
    private LocalDate data;

    /**
      true  = COMPLETATO
      false = IN_PROGRAMMA
     **/
    @Column(nullable = false)
    private boolean stato;
}
