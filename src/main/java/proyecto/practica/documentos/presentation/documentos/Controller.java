package proyecto.practica.documentos.presentation.documentos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import proyecto.practica.documentos.logic.Service;
import proyecto.practica.documentos.logic.Tipo;
import proyecto.practica.documentos.security.UserDetailsImp;

@org.springframework.stereotype.Controller("documentosController")
@SessionAttributes("tipoSeleccionado")
@RequestMapping("/presentation/documentos")
public class Controller {

    @Autowired
    private Service service;

    // Inicializa el tipo seleccionado en sesión (vacío al inicio)
    @ModelAttribute("tipoSeleccionado")
    public Tipo tipoSeleccionado() {
        return new Tipo();
    }

    // Muestra la página principal de documentos
    @GetMapping("/show")
    public String show(Model model,
                       @ModelAttribute("tipoSeleccionado") Tipo tipoSeleccionado,
                       @AuthenticationPrincipal UserDetailsImp userDetails) {

        String usuarioId = userDetails.getUsuario().getId();

        // Lista de tipos para el <select>
        model.addAttribute("tiposList", service.tiposAll());

        // Documentos filtrados por el tipo seleccionado (si hay alguno)
        if (tipoSeleccionado.getId() != null && !tipoSeleccionado.getId().isEmpty()) {
            model.addAttribute("documentosList",
                    service.documentosPorTipo(tipoSeleccionado.getId()));
        }

        // Mis documentos del usuario activo
        model.addAttribute("misDocumentosList", service.misDocumentos(usuarioId));

        return "presentation/documentos/ViewDocumentos";
    }

    // Filtra documentos por tipo cuando el usuario presiona "Ir"
    @PostMapping("/filtrar")
    public String filtrar(Model model,
                          @ModelAttribute("tipoSeleccionado") Tipo tipoSeleccionado) {
        return "redirect:/presentation/documentos/show";
    }

    // Agrega un documento a "Mis Documentos"
    @GetMapping("/agregar/{documentoId}")
    public String agregar(@PathVariable("documentoId") String documentoId,
                          @AuthenticationPrincipal UserDetailsImp userDetails) {

        String usuarioId = userDetails.getUsuario().getId();
        service.agregarDocumento(usuarioId, documentoId);

        return "redirect:/presentation/documentos/show";
    }
}
