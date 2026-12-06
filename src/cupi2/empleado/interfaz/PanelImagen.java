package cupi2.empleado.interfaz;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PanelImagen extends JPanel {
    private JLabel lblBanner;

    public PanelImagen() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(650, 150));
        setBackground(new Color(0, 153, 153));
        
        lblBanner = new JLabel("EL EMPLEADO", SwingConstants.CENTER);
        lblBanner.setFont(new Font("Arial", Font.BOLD, 40));
        lblBanner.setForeground(Color.WHITE);
        add(lblBanner, BorderLayout.CENTER);

        File imgBanner = new File("banner.png");
        if (imgBanner.exists()) {
            ImageIcon icono = new ImageIcon("banner.png");
            Image img = icono.getImage().getScaledInstance(650, 150, Image.SCALE_SMOOTH);
            lblBanner.setIcon(new ImageIcon(img));
            lblBanner.setText("");
        }
    }
}
