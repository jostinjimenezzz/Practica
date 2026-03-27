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

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "tipo")
    private Tipo tipo;

    public void setId(String id) {
        this.id = id;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setMonto(Float monto) {
        this.monto = monto;
    }

    public void setTimbres(Float timbres) {
        this.timbres = timbres;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Float getMonto() {
        return monto;
    }

    public Float getTimbres() {
        return timbres;
    }

    public Tipo getTipo() {
        return tipo;
    }
}