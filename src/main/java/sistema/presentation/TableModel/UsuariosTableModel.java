package sistema.presentation.TableModel;

import sistema.logic.entities.Usuario;
import java.util.List;

public class UsuariosTableModel extends AbstractTableModel<Usuario> implements javax.swing.table.TableModel {

    public static final int ID = 0;
    public static final int NOMBRE = 1;
    public static final int PASSWORD = 2;

    public UsuariosTableModel(int[] cols, List<Usuario> rows) {
        super(cols, rows);
    }

    @Override
    protected void initColNames() {
        colNames = new String[3];
        colNames[ID] = "Id";
        colNames[NOMBRE] = "Nombre";
        colNames[PASSWORD] = "Password";
    }

    @Override
    protected Object getPropetyAt(Usuario e, int col) {
        switch (cols[col]) {
            case ID:
                return e.getId();
            case NOMBRE:
                return e.getNombre();
            case PASSWORD:
                return e.getClave();
            default:
                return "";
        }
    }
}