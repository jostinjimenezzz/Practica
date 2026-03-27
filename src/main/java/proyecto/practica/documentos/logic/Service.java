package proyecto.practica.documentos.logic;

import proyecto.practica.documentos.data.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@org.springframework.stereotype.Service
public class Service {

    @Autowired private TipoRepository tipos;
    @Autowired private DocumentoRepository documentos;
    @Autowired private LineaRepository lineas;
    @Autowired private UsuarioRepository usuarios;

    // Para poblar el <select> de tipos en la vista
    public List<Tipo> tiposAll() {
        return tipos.findAll();
    }

    // Para listar documentos filtrados por tipo
    public List<Documento> documentosPorTipo(String tipoId) {
        Tipo tipo = tipos.findById(tipoId).orElseThrow();
        return documentos.findByTipo(tipo);
    }

    // Para mostrar "Mis Documentos" del usuario activo
    public List<Linea> misDocumentos(String usuarioId) {
        Usuario usuario = usuarios.findById(usuarioId).orElseThrow();
        return lineas.findByUsuario(usuario);
    }

    // Para agregar o sumar cantidad en "Mis Documentos"
    public void agregarDocumento(String usuarioId, String documentoId) {
        Usuario usuario = usuarios.findById(usuarioId).orElseThrow();
        Documento documento = documentos.findById(documentoId).orElseThrow();

        Linea linea = lineas.findByUsuarioAndDocumento(usuario, documento);
        if (linea != null) {
            linea.setCantidad(linea.getCantidad() + 1);
            lineas.save(linea);
        } else {
            Linea nueva = new Linea();
            nueva.setUsuario(usuario);
            nueva.setDocumento(documento);
            nueva.setCantidad(1);
            lineas.save(nueva);
        }
    }
}

