package UserInterface.Form;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JPanel;

import Infrastucture.Resource.IAStyle;

public class MainPanel extends JPanel {

    public MainPanel() {
        customizeComponent();
    }

    private void customizeComponent() {
        setLayout(new BorderLayout());

        // Tamaño coherente con el JFrame
        setPreferredSize(new Dimension(700, 800));

        // Estilo visual (USANDO TU IAStyle REAL)
        setBackground(IAStyle.COLOR_BACKGROUND);
        setBorder(IAStyle.createBorderRect()); //AQUÍ ESTÁ LA CLAVE
        setFont(IAStyle.FONT);
    }
}


