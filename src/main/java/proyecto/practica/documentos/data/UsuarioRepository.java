package proyecto.practica.documentos.data;
import proyecto.practica.documentos.logic.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
}
