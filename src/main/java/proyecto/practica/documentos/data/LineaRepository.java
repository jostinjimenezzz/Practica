package proyecto.practica.documentos.data;
import proyecto.practica.documentos.logic.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LineaRepository extends JpaRepository<Linea, Integer> {
    List<Linea> findByUsuario(Usuario usuario);
    Linea findByUsuarioAndDocumento(Usuario usuario, Documento documento);
}
