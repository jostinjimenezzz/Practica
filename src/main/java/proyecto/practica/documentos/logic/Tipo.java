package proyecto.practica.documentos.logic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tipo")
public class Tipo {
    @Id
    @Column(name = "id", nullable = false, length = 10)
    private String id;

    @Column(name = "nombre", nullable = false, length = 30)
    private String nombre;

}