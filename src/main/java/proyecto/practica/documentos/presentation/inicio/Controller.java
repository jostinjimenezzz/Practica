package proyecto.practica.documentos.presentation.inicio;
import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller("inicioController")
public class Controller {

    @GetMapping("/")
    public String inicio() {
        return "presentation/inicio/ViewInicio";
    }
}
