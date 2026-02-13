package ViaggiAziendali.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "dipendenti")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Dipendente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cognome;

    @Column(nullable = false)
    private String email;

    @Column(name = "avatar_url")
    private String avatarUrl;
}

