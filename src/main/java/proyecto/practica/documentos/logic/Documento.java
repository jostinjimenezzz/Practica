package proyecto.practica.documentos.logic;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "documento")
public class Documento {
    @Id
    @Column(name = "id", nullable = false, length = 10)
    private String id;

    @Column(name = "descripcion", nullable = false, length = 50)
    private String descripcion;

    @Column(name = "monto")
    private Float monto;

    @Column(name = "timbres")
    private Float timbres;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo")
    private Tipo tipo;

}