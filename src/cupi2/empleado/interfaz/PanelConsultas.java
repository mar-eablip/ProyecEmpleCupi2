package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;

public class PanelConsultas extends JPanel {
    private InterfazEmpleado principal;
    private JTextField txtEdad, txtAntiguedad, txtPrestaciones;

    public PanelConsultas(InterfazEmpleado pPrincipal) {
        this.principal = pPrincipal;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Cálculos"));

        JPanel panelBotones = new JPanel(new GridLayout(3, 1, 5, 5));
        JPanel panelResultados = new JPanel(new GridLayout(3, 1, 5, 5));

        JButton btnEdad = new JButton("Calcular edad");
        btnEdad.addActionListener(e -> principal.calcularEdadEmpleado());
        JButton btnAntiguedad = new JButton("Calcular antigüedad");
        btnAntiguedad.addActionListener(e -> principal.calcularAntiguedadEmpleado());
        JButton btnPrestaciones = new JButton("Calcular prestaciones");
        btnPrestaciones.addActionListener(e -> principal.calcularPrestacionesEmpleado());

        panelBotones.add(btnEdad); panelBotones.add(btnAntiguedad); panelBotones.add(btnPrestaciones);

        txtEdad = new JTextField(); txtEdad.setEditable(false);
        txtAntiguedad = new JTextField(); txtAntiguedad.setEditable(false);
        txtPrestaciones = new JTextField(); txtPrestaciones.setEditable(false);

        panelResultados.add(txtEdad); panelResultados.add(txtAntiguedad); panelResultados.add(txtPrestaciones);

        add(panelBotones, BorderLayout.WEST);
        add(panelResultados, BorderLayout.CENTER);
    }

    public void mostrarEdad(int edad) { txtEdad.setText(edad + " años"); }
    public void mostrarAntiguedad(int antiguedad) { txtAntiguedad.setText(antiguedad + " años"); }
    public void mostrarPrestaciones(double prestaciones) { txtPrestaciones.setText("$" + prestaciones); }
    public void limpiar() { txtEdad.setText(""); txtAntiguedad.setText(""); txtPrestaciones.setText(""); }
}
