package UserInterface.Form;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Infrastucture.Resource.IAStyle;

public class LoginPanel extends JPanel {

    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnLogin;

    public LoginPanel() {

        setLayout(new GridLayout(3, 2, 10, 10));
        setBackground(IAStyle.COLOR_BACKGROUND);
        setBorder(IAStyle.createBorderRect());

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(IAStyle.FONT);
        lblUsuario.setForeground(IAStyle.COLOR_FONT);

        txtUsuario = new JTextField();
        txtUsuario.setFont(IAStyle.FONT);
        txtUsuario.setBorder(IAStyle.createBorderRect());

        JLabel lblClave = new JLabel("Clave:");
        lblClave.setFont(IAStyle.FONT);
        lblClave.setForeground(IAStyle.COLOR_FONT);

        txtClave = new JPasswordField();
        txtClave.setFont(IAStyle.FONT);
        txtClave.setBorder(IAStyle.createBorderRect());

        btnLogin = new JButton("Ingresar");
        btnLogin.setFont(IAStyle.FONT_BOLD);
        btnLogin.setForeground(IAStyle.COLOR_FONT);
        btnLogin.setCursor(IAStyle.CURSOR_HAND);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(IAStyle.createBorderRect());

        add(lblUsuario);
        add(txtUsuario);

        add(lblClave);
        add(txtClave);

        add(new JLabel(""));
        add(btnLogin);

        // Acción básica (solo prueba)
        btnLogin.addActionListener(e -> {
            String user = txtUsuario.getText();
            String pass = new String(txtClave.getPassword());

            System.out.println("Usuario: " + user);
            System.out.println("Clave: " + pass);
        });
    }

    // Getters (listos para la capa de negocio)
    public JTextField getTxtUsuario() {
        return txtUsuario;
    }

    public JPasswordField getTxtClave() {
        return txtClave;
    }

    public JButton getBtnLogin() {
        return btnLogin;
    }
}

