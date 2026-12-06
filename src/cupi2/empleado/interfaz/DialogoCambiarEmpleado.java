package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;
import cupi2.empleado.mundo.Fecha;

public class DialogoCambiarEmpleado extends JDialog {
    private InterfazEmpleado principal;
    private JTextField txtNombre, txtApellido, txtFecNac, txtFecIng, txtSalario, txtImagen;
    private JComboBox<String> cbGenero;

    public DialogoCambiarEmpleado(InterfazEmpleado pPrincipal) {
        super(pPrincipal, "Cambiar Empleado", true);
        this.principal = pPrincipal;
        setSize(350, 400);
        setLocationRelativeTo(pPrincipal);
        setLayout(new GridLayout(8, 2, 5, 5));

        add(new JLabel("Nombre:")); txtNombre = new JTextField(); add(txtNombre);
        add(new JLabel("Apellido:")); txtApellido = new JTextField(); add(txtApellido);
        add(new JLabel("Género:")); cbGenero = new JComboBox<>(new String[]{"Femenino", "Masculino"}); add(cbGenero);
        add(new JLabel("F. Nac (dd/mm/aaaa):")); txtFecNac = new JTextField(); add(txtFecNac);
        add(new JLabel("F. Ing (dd/mm/aaaa):")); txtFecIng = new JTextField(); add(txtFecIng);
        add(new JLabel("Salario:")); txtSalario = new JTextField(); add(txtSalario);
        add(new JLabel("Ruta Imagen:")); txtImagen = new JTextField(); add(txtImagen);

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(e -> aceptar());
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());

        add(btnAceptar); add(btnCancelar);
    }

    private void aceptar() {
        try {
            String nombre = txtNombre.getText();
            String apellido = txtApellido.getText();
            int genero = cbGenero.getSelectedIndex();
            
            String[] fn = txtFecNac.getText().split("/");
            Fecha fNac = new Fecha(Integer.parseInt(fn[0]), Integer.parseInt(fn[1]), Integer.parseInt(fn[2]));
            
            String[] fi = txtFecIng.getText().split("/");
            Fecha fIng = new Fecha(Integer.parseInt(fi[0]), Integer.parseInt(fi[1]), Integer.parseInt(fi[2]));
            
            double salario = Double.parseDouble(txtSalario.getText());
            String imagen = txtImagen.getText();

            if (salario < 0) {
                JOptionPane.showMessageDialog(this, "El salario no puede ser negativo", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            principal.cambiarEmpleado(nombre, apellido, genero, fNac, fIng, salario, imagen);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Datos invalidos. Revise el formato (ej. 15/08/1990)", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}