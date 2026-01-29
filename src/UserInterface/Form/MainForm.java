package UserInterface.Form;

import java.awt.BorderLayout;
import java.awt.Container;
import javax.swing.JFrame;
import javax.swing.JPanel;
import Infrastructure.Resource.IAStyle; 

public class MainForm extends JFrame {

   
    private MenuPanel pnlMenu = new MenuPanel();
    
    // CAMBIO CLAVE: Iniciamos directamente con el panel del Examen
    private JPanel pnlMain = new tvExoPanel(); 

    public MainForm(String titleApp) {
        customizeComponent(titleApp);

        // --- Acciones del menú ---
        
        // Botón Home -> Regresa al panel del Examen (ExoTrooper)
        pnlMenu.btnHome.addActionListener(e -> setPanel(new tvExoPanel()));
        
        // Botón Login -> (Si tienes un panel de login visual, ponlo aqui)
        pnlMenu.btnLogin.addActionListener(e -> setPanel(new LoginPanel())); 
        
        // Botones opcionales (puedes dejarlos o quitarlos según el examen)
        pnlMenu.btnSexo.addActionListener(e -> setPanel(new SexoPanel()));
        pnlMenu.btnLocalidad.addActionListener(e -> setPanel(new tvExoPanel())); // Reusamos el del examen

        // Botón de prueba
        pnlMenu.btnTest.addActionListener(
            e -> IAStyle.showError("Mensaje de prueba")
        );
    }

    /**
     * Cambia el panel central dinámicamente
     */
    private void setPanel(JPanel formularioPanel) {
        Container container = getContentPane();
        container.remove(pnlMain);
        pnlMain = formularioPanel;
        container.add(pnlMain, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    /**
     * Configuración general del JFrame
     */
    private void customizeComponent(String titleApp) {
        setTitle(titleApp);
        setSize(930, 600); // Ajusté un poco el alto para que se vea compacto
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());
        
        // Menú a la izquierda
        container.add(pnlMenu, BorderLayout.WEST);
        
        // Panel del Examen al centro
        container.add(pnlMain, BorderLayout.CENTER);

        setVisible(true);
    }
}