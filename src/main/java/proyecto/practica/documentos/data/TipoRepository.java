package proyecto.practica.documentos.data;
import proyecto.practica.documentos.logic.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoRepository extends JpaRepository<Tipo, String> {
}
