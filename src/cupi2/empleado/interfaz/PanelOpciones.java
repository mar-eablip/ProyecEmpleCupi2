package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;

public class PanelOpciones extends JPanel {
    private InterfazEmpleado principal;

    public PanelOpciones(InterfazEmpleado pPrincipal) {
        this.principal = pPrincipal;
        setLayout(new GridLayout(1, 3, 5, 5));
        setBorder(BorderFactory.createTitledBorder("Opciones"));
        
        JButton btnCambiarEmpleado = new JButton("Cambiar empleado");
        btnCambiarEmpleado.addActionListener(e -> principal.mostrarDialogoCambiarEmpleado());
        
        JButton btnOpcion1 = new JButton("Opción 1");
        btnOpcion1.addActionListener(e -> principal.reqFuncOpcion1());
        
        JButton btnOpcion2 = new JButton("Opción 2");
        btnOpcion2.addActionListener(e -> principal.reqFuncOpcion2());
        
        add(btnCambiarEmpleado); add(btnOpcion1); add(btnOpcion2);
    }
}
