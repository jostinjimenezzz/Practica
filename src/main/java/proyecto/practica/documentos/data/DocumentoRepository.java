package proyecto.practica.documentos.data;
import proyecto.practica.documentos.logic.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentoRepository extends JpaRepository<Documento, String> {
    List<Documento> findByTipo(Tipo tipo);
}
