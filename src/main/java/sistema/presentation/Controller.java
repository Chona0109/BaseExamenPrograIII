package sistema.presentation;

import sistema.logic.Service;
import sistema.logic.entities.Usuario;

public class Controller {
    private Model model;
    private View view;
    private Service service;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
        this.service = Service.instance();

        // Botón Ingresar
        view.getIngresarButton().addActionListener(e -> {
            String id = view.getIdField().getText();
            String clave = new String(view.getPasswordField().getPassword());

            try {
                Usuario u = service.login(id, clave);
                model.setMensaje("Bienvenido " + u.getId());
            } catch (Exception ex) {
                model.setMensaje("Error: " + ex.getMessage());
            }
        });

        // Botón Guardar (nuevo usuario)
        view.getGuardarButton().addActionListener(e -> {
            String id = view.getIdField().getText();
            String clave = new String(view.getPasswordField().getPassword());

            if(id.isEmpty() || clave.isEmpty()) {
                model.setMensaje("Debe ingresar usuario y clave");
                return;
            }

            Usuario nuevo = new Usuario(id,"", clave);
            service.registrarUsuario(nuevo);
            model.setMensaje("Usuario registrado correctamente");


            view.getTableModel().setRows(service.listarUsuarios());
        });

        // Escuchar cambios en el modelo
        model.addPropertyChangeListener(evt -> {
            if ("mensaje".equals(evt.getPropertyName())) {
                view.getLabel().setText("Mensaje: " + evt.getNewValue());
            }
        });

        // Inicializar tabla con usuarios existentes
        view.getTableModel().setRows(service.listarUsuarios());
    }
}