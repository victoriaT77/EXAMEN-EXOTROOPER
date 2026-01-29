package UserInterface.Form;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Infrastucture.Resource.IAStyle;

public class MenuPanel extends JPanel {

    // Botones (los tuyos)
    public JButton btnHome       = new JButton("Home");
    public JButton btnLogin      = new JButton("Login");
    public JButton btnSexo       = new JButton("Sexo");
    public JButton btnLocalidad  = new JButton("Localidad");
    public JButton btnTest       = new JButton("Test");

    public MenuPanel() {
        customizePanel();
    }

    private void customizePanel() {

        setLayout(new BorderLayout(0, 10));
        setPreferredSize(new Dimension(230, 600));
        setBackground(IAStyle.COLOR_BACKGROUND);
        setBorder(IAStyle.createBorderRect());

        // ---------- LOGO ----------
        JLabel lblLogo = createLogoLabel();
        add(lblLogo, BorderLayout.NORTH);

        // ---------- BOTONES ----------
        JPanel pnlButtons = new JPanel();
        pnlButtons.setBackground(IAStyle.COLOR_BACKGROUND);
        pnlButtons.setLayout(new java.awt.GridLayout(5, 1, 0, 10));

        styleButton(btnHome);
        styleButton(btnLogin);
        styleButton(btnSexo);
        styleButton(btnLocalidad);
        styleButton(btnTest);

        pnlButtons.add(btnHome);
        pnlButtons.add(btnLogin);
        pnlButtons.add(btnSexo);
        pnlButtons.add(btnLocalidad);
        pnlButtons.add(btnTest);

        add(pnlButtons, BorderLayout.CENTER);
    }

    // ---------- LOGO helper ----------
    private JLabel createLogoLabel() {

        URL logoURL = IAStyle.URL_LOGO;

        if (logoURL == null) {
            JLabel lbl = new JLabel("LOGO", JLabel.CENTER);
            lbl.setFont(IAStyle.FONT_BOLD);
            lbl.setForeground(IAStyle.COLOR_FONT);
            return lbl;
        }

        ImageIcon icon = new ImageIcon(logoURL);
        Image scaled = icon.getImage().getScaledInstance(
                120,
                120,
                Image.SCALE_SMOOTH
        );

        JLabel lblLogo = new JLabel(new ImageIcon(scaled), JLabel.CENTER);
        lblLogo.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 10, 15, 10));
        return lblLogo;
    }

    // ---------- Botón helper ----------
    private void styleButton(JButton btn) {
        btn.setFont(IAStyle.FONT_BOLD);
        btn.setForeground(IAStyle.COLOR_FONT);
        btn.setBackground(IAStyle.COLOR_BACKGROUND);
        btn.setCursor(IAStyle.CURSOR_HAND);
        btn.setFocusPainted(false);
        btn.setBorder(IAStyle.createBorderRect());
    }
}
