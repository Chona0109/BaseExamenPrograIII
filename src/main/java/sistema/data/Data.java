package sistema.data;

import sistema.logic.entities.Usuario;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement // Muy importante
public class Data {
    private List<Usuario> usuarios = new ArrayList<>();

    public Data() { } // JAXB necesita constructor vacío

    @XmlElementWrapper(name = "usuarios") // envuelve la lista en un tag <usuarios>
    @XmlElement(name = "usuario")         // cada elemento será <usuario>
    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    // Método auxiliar
    public void addUsuario(Usuario u) {
        usuarios.add(u);
    }

    public Usuario findUsuario(String id) {
        return usuarios.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }
}