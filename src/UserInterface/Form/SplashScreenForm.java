package UserInterface.Form;

import java.awt.BorderLayout;
import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

import Infrastucture.Resource.IAStyle;

public abstract class SplashScreenForm {

    private static JFrame frmSplash;
    private static JProgressBar prbLoading;
    private static JLabel lblSplash;

    // Tamaño deseado del splash (ajústalo a gusto)
    private static final int SPLASH_WIDTH  = 360;
    private static final int SPLASH_HEIGHT = 240;

    public static void show() {

        URL splashURL = IAStyle.URL_SPLASH;

        if (splashURL == null) {
            IAStyle.showError(
                "No se encontró Splash.png\n" +
                "Verifica: /UserInterface/Resource/Img/Splash.png"
            );
            return;
        }

        // ---------- Escalar imagen ----------
        ImageIcon originalIcon = new ImageIcon(splashURL);
        Image scaledImage = originalIcon.getImage().getScaledInstance(
                SPLASH_WIDTH,
                SPLASH_HEIGHT,
                Image.SCALE_SMOOTH
        );

        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        lblSplash = new JLabel(scaledIcon);

        // ---------- Barra ----------
        prbLoading = new JProgressBar(0, 100);
        prbLoading.setStringPainted(true);
        prbLoading.setFont(IAStyle.FONT_SMALL);
        prbLoading.setForeground(IAStyle.COLOR_FONT);
        prbLoading.setBackground(IAStyle.COLOR_BACKGROUND);
        prbLoading.setBorder(IAStyle.createBorderRect());

        // ---------- Frame ----------
        frmSplash = new JFrame();
        frmSplash.setUndecorated(true);
        frmSplash.setLayout(new BorderLayout());
        frmSplash.add(lblSplash, BorderLayout.CENTER);
        frmSplash.add(prbLoading, BorderLayout.SOUTH);

        frmSplash.setSize(
            SPLASH_WIDTH,
            SPLASH_HEIGHT + 26
        );

        frmSplash.setLocationRelativeTo(null);
        frmSplash.setVisible(true);

        // ---------- Simulación de carga ----------
        for (int i = 0; i <= 100; i++) {
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                IAStyle.showError("Error en Splash\n" + e.getMessage());
            }
            prbLoading.setValue(i);
        }

        frmSplash.dispose();
    }
}

