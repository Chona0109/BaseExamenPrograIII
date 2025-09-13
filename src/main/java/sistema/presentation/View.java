package sistema.presentation;

import sistema.presentation.TableModel.UsuariosTableModel;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class View extends JFrame {
    private JTextField ID;
    private JPasswordField password;
    private JButton Ingresar;
    private JButton Guardar;
    private JLabel label;
    private JTable tableUsuarios;
    private UsuariosTableModel tableModel;

    public View() {
        super("Login MVC");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Campos de usuario
        ID = new JTextField(10);
        password = new JPasswordField(10);
        Ingresar = new JButton("Ingresar");
        Guardar = new JButton("Guardar");
        label = new JLabel("Mensaje: ");

        add(new JLabel("Usuario:"));
        add(ID);
        add(new JLabel("Clave:"));
        add(password);
        add(Ingresar);
        add(Guardar);
        add(label);

        // Tabla de usuarios
        tableModel = new UsuariosTableModel(new int[]{0,1,2}, List.of());
        tableUsuarios = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableUsuarios);
        scrollPane.setPreferredSize(new Dimension(450, 150));
        add(scrollPane);
    }

    // Getters
    public JTextField getIdField() { return ID; }
    public JPasswordField getPasswordField() { return password; }
    public JButton getIngresarButton() { return Ingresar; }
    public JButton getGuardarButton() { return Guardar; }
    public JLabel getLabel() { return label; }
    public UsuariosTableModel getTableModel() { return tableModel; }
}