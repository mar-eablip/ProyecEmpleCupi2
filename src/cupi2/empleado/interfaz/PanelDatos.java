package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import cupi2.empleado.mundo.Empleado;

public class PanelDatos extends JPanel {
    private InterfazEmpleado principal;
    private JTextField txtNombre, txtApellido, txtGenero, txtFecNac, txtFecIng, txtSalario;
    private JLabel lblFoto;
    private JButton btnModificarSalario;

    public PanelDatos(InterfazEmpleado pPrincipal) {
        this.principal = pPrincipal;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Datos"));

        JPanel panelCampos = new JPanel(new GridLayout(7, 2, 5, 5));
        panelCampos.add(new JLabel("Nombre:")); txtNombre = new JTextField(); txtNombre.setEditable(false); panelCampos.add(txtNombre);
        panelCampos.add(new JLabel("Apellido:")); txtApellido = new JTextField(); txtApellido.setEditable(false); panelCampos.add(txtApellido);
        panelCampos.add(new JLabel("Género:")); txtGenero = new JTextField(); txtGenero.setEditable(false); panelCampos.add(txtGenero);
        panelCampos.add(new JLabel("Fecha de nacimiento:")); txtFecNac = new JTextField(); txtFecNac.setEditable(false); panelCampos.add(txtFecNac);
        panelCampos.add(new JLabel("Fecha de ingreso:")); txtFecIng = new JTextField(); txtFecIng.setEditable(false); panelCampos.add(txtFecIng);
        panelCampos.add(new JLabel("Salario:")); txtSalario = new JTextField(); txtSalario.setEditable(false); panelCampos.add(txtSalario);
        
        btnModificarSalario = new JButton("Modificar salario");
        btnModificarSalario.addActionListener(e -> principal.modificarSalario());
        panelCampos.add(new JLabel("")); panelCampos.add(btnModificarSalario);

        JPanel panelFoto = new JPanel(new BorderLayout());
        panelFoto.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        panelFoto.setPreferredSize(new Dimension(150, 150));
        lblFoto = new JLabel("Sin foto", SwingConstants.CENTER);
        panelFoto.add(lblFoto, BorderLayout.CENTER);

        add(panelCampos, BorderLayout.CENTER);
        add(panelFoto, BorderLayout.EAST);
    }

    public void actualizar(Empleado emp) {
        txtNombre.setText(emp.darNombre());
        txtApellido.setText(emp.darApellido());
        txtGenero.setText(emp.darGenero() == 0 ? "Femenino" : "Masculino");
        txtFecNac.setText(emp.darFechaNacimiento().toString());
        txtFecIng.setText(emp.darFechaIngreso().toString());
        txtSalario.setText(String.valueOf(emp.darSalario()));

        String ruta = emp.darImagen();
        if (ruta != null && !ruta.isEmpty()) {
            File archivo = new File(ruta);
            if (archivo.exists()) {
                ImageIcon icono = new ImageIcon(ruta);
                Image img = icono.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                lblFoto.setIcon(new ImageIcon(img));
                lblFoto.setText("");
            } else {
                lblFoto.setIcon(null);
                lblFoto.setText("No encontrada");
            }
        } else {
            lblFoto.setIcon(null);
            lblFoto.setText("Sin foto");
        }
    }
}
