package Infrastucture.Resource;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public abstract class IAStyle {

    // ---------------- COLORES ----------------
    public static final Color COLOR_FONT =
            new Color(155, 89, 182);      // Morado suave

    public static final Color COLOR_FONT_LIGHT =
            new Color(180, 180, 180);     // Gris claro

    public static final Color COLOR_CURSOR =
            Color.BLACK;

    public static final Color COLOR_BORDER =
            new Color(236, 112, 199);     // Rosado

    public static final Color COLOR_BACKGROUND =
            new Color(252, 228, 236);     // Rosado pastel

    public static final Color COLOR_BUTTON =
            new Color(186, 85, 211);      // Morado medio

    // ---------------- FUENTES ----------------
    public static final Font FONT =
            new Font("JetBrains Mono", Font.PLAIN, 14);

    public static final Font FONT_BOLD =
            new Font("JetBrains Mono", Font.BOLD, 14);

    public static final Font FONT_SMALL =
            new Font("JetBrains Mono", Font.PLAIN, 10);

    // ---------------- ALINEACIÓN ----------------
    public static final int ALIGNMENT_LEFT   = SwingConstants.LEFT;
    public static final int ALIGNMENT_RIGHT  = SwingConstants.RIGHT;
    public static final int ALIGNMENT_CENTER = SwingConstants.CENTER;

    // ---------------- CURSORES ----------------
    public static final Cursor CURSOR_HAND =
            new Cursor(Cursor.HAND_CURSOR);

    public static final Cursor CURSOR_DEFAULT =
            new Cursor(Cursor.DEFAULT_CURSOR);

    // ---------------- RECURSOS ----------------
    public static final URL URL_MAIN =
            IAStyle.class.getResource("src\\Infrastucture\\Resource\\Img\\Logo.png");

    public static final URL URL_LOGO =
            IAStyle.class.getResource("/UserInterface/Resource/Img/Logo.png");

    public static final URL URL_SPLASH =
            IAStyle.class.getResource("src\\Infrastucture\\Resource\\Img\\Logo.png");

    public static final URL URL_MENU =
            IAStyle.class.getResource("/UserInterface/Resource/Img/Menu.png");

    // ---------------- BORDES ----------------
    public static CompoundBorder createBorderRect() {
        return BorderFactory.createCompoundBorder(
                new LineBorder(COLOR_BORDER, 1),
                new EmptyBorder(6, 8, 6, 8)
        );
    }

    // ---------------- MENSAJES ----------------
    public static void showMsg(String msg) {
        JOptionPane.showMessageDialog(
                null,
                msg,
                "IA Assistant",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showError(String msg) {
        JOptionPane.showMessageDialog(
                null,
                msg,
                "IA Assistant - Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

