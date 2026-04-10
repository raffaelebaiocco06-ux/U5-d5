package raffaele.u5d5.entities;

import jakarta.persistence.*;
import lombok.*;
import raffaele.u5d5.enumm.Tipopostazione;

@Entity
@Table(name = "postazioni")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

public class Postazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String descrizione;
    @Column(nullable = false)
    private int nmaxoccupanti;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Tipopostazione tipopostazione;
    @ManyToOne
    @JoinColumn(name = "id-edificio",nullable = false)
    private Edificio edificio;

}
