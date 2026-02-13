package ViaggiAziendali.entities;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "prenotazioni")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Prenotazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_richiesta", nullable = false)
    private LocalDateTime dataRichiesta;

    @Column(name = "note_preferenze")
    private String notePreferenze;


    @ManyToOne(optional = false)
    @JoinColumn(name = "dipendente_id", nullable = false)
    private Dipendente dipendente;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "viaggio_id", nullable = false)
    private Viaggio viaggio;
}
