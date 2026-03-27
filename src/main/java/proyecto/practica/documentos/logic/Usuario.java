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
@Table(name = "usuario")
public class Usuario {
    @Id
    @Column(name = "id", nullable = false, length = 10)
    private String id;

    @Column(name = "clave", nullable = false, length = 100)
    private String clave;

    @Column(name = "rol", nullable = false, length = 10)
    private String rol;

    public String getId() {
        return id;
    }

    public String getClave() {
        return clave;
    }

    public String getRol() {
        return rol;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}