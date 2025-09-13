package sistema.presentation;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class Model {
    private String mensaje; // Estado de ejemplo
    private PropertyChangeSupport pcs;

    public Model() {
        pcs = new PropertyChangeSupport(this);
        mensaje = "";
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        pcs.removePropertyChangeListener(listener);
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        String old = this.mensaje;
        this.mensaje = mensaje;
        pcs.firePropertyChange("mensaje", old, mensaje);
    }
}