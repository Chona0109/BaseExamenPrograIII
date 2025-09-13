package sistema.logic;

import sistema.data.Data;
import sistema.data.XmlPersister;
import sistema.logic.entities.Usuario;

import java.util.List;

public class Service {
    private static Service theInstance;
    private Data data;

    private Service() {
        try {
            data = XmlPersister.instance().load();
        } catch (Exception e) {
            data = new Data(); // Si no existe el XML, se crea uno nuevo
        }
    }

    public static Service instance() {
        if (theInstance == null) theInstance = new Service();
        return theInstance;
    }

    public Usuario login(String id, String clave) throws Exception {
        Usuario u = data.findUsuario(id);
        if (u == null) throw new Exception("Usuario no existe");
        if (!u.getClave().equals(clave)) throw new Exception("Clave incorrecta");
        return u;
    }

    public List<Usuario> listarUsuarios() {
        return data.getUsuarios();
    }

    public void registrarUsuario(Usuario u) {
        data.addUsuario(u);
        try {
            XmlPersister.instance().store(data); // Guarda los cambios automáticamente
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}