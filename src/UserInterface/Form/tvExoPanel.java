package UserInterface.Form;

import BusinessLogic.Entities.tvEXOBOT;
import BusinessLogic.Entities.tvExoMedico;
import BusinessLogic.Entities.tvExoAsalto;
import Infrastructure.tvCMD;
import Infrastructure.Tools.CMDColor; 
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class tvExoPanel extends JPanel {

    // Componentes visuales
    private JTable tvTablaExobots;
    private DefaultTableModel tvModeloTabla;
    private JComboBox<String> tvCmbTipoExobot;
    private JButton tvBtnAgregar;
    private JButton tvBtnBuscar;   [cite_start]// Puntos extra [cite: 89]
    private JButton tvBtnEntrenar;
    private JButton tvBtnAccion;

    // Lista en memoria
    private ArrayList<tvEXOBOT> tvListaRobots;
    private int tvContadorId = 1;

    public tvExoPanel() {
        // Configuración del Panel
        this.setLayout(null); // Layout absoluto como en tu ejemplo
        this.setBackground(Color.WHITE); // Fondo blanco limpio
        
        tvListaRobots = new ArrayList<>();
        tvInicializarComponentes();
    }

    private void tvInicializarComponentes() {
        // --- 1. DATOS DEL ALUMNO ---
        JLabel lblAlumno = new JLabel("Alumno: Victoria Torres - Cédula: 0850426867");
        lblAlumno.setBounds(20, 10, 400, 20);
        lblAlumno.setForeground(Color.BLUE);
        this.add(lblAlumno);

        // --- 2. COMBO Y BOTONES SUPERIORES ---
        String[] tipos = {"ExoInfanteria", "ExoAsalto", "ExoMedico", "ExoComando"};
        tvCmbTipoExobot = new JComboBox<>(tipos);
        tvCmbTipoExobot.setBounds(20, 40, 150, 30);
        this.add(tvCmbTipoExobot);

        // Botón Agregar
        tvBtnAgregar = new JButton("Agregar");
        tvBtnAgregar.setBounds(180, 40, 100, 30);
        tvBtnAgregar.setBackground(new Color(220, 220, 220));
        tvBtnAgregar.addActionListener(e -> tvAgregarExobot());
        this.add(tvBtnAgregar);

        // Botón Buscar (Punto Extra)
        tvBtnBuscar = new JButton("Buscar");
        tvBtnBuscar.setBounds(290, 40, 100, 30);
        tvBtnBuscar.addActionListener(e -> tvBuscarPorTipo());
        this.add(tvBtnBuscar);

        // --- 3. TABLA (GRILLA) ---
        String[] columnas = {"IdExobot", "TipoExobot", "Entreno", "No. Accion"};
        
        // Modelo no editable
        tvModeloTabla = new DefaultTableModel(null, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tvTablaExobots = new JTable(tvModeloTabla);
        JScrollPane scrollPane = new JScrollPane(tvTablaExobots);
        scrollPane.setBounds(20, 90, 600, 250); // Ajusta tamaño según necesites
        this.add(scrollPane);

        // --- 4. BOTONES INFERIORES ---
        tvBtnEntrenar = new JButton("Entrenar \"AcciónArma\"");
        tvBtnEntrenar.setBounds(20, 360, 200, 40);
        tvBtnEntrenar.addActionListener(e -> tvEntrenarRobot());
        this.add(tvBtnEntrenar);

        tvBtnAccion = new JButton("\"Acción_TipoArma\"");
        tvBtnAccion.setBounds(240, 360, 200, 40);
        tvBtnAccion.addActionListener(e -> tvAccionRobot());
        this.add(tvBtnAccion);
    }

    // --- MÉTODOS DE LÓGICA ---

    private void tvAgregarExobot() {
        String tipoSeleccionado = (String) tvCmbTipoExobot.getSelectedItem();
        tvEXOBOT nuevoRobot = null;

        [cite_start]// Lógica de creación según selección [cite: 8-19]
        switch (tipoSeleccionado) {
            case "ExoMedico":
                nuevoRobot = new tvExoMedico(tvContadorId++);
                break;
            case "ExoAsalto":
                nuevoRobot = new tvExoAsalto(tvContadorId++); 
                break;
            // Agrega aquí los casos para Infa y Comando si tienes las clases
            default:
                // Si no tienes la clase creada, usa una genérica o asalto por ahora
                 nuevoRobot = new tvExoAsalto(tvContadorId++);
                 nuevoRobot = new tvExoMedico(tvContadorId++); // Temporal para que no falle
                break;
        }

        if (nuevoRobot != null) {
            tvListaRobots.add(nuevoRobot);
            tvMostrarGrilla(tvListaRobots);
            tvCMD.tvWriteLog("Agregado nuevo robot: " + tipoSeleccionado, "INFO");
        }
    }

    [cite_start]// [cite: 89] Punto extra: Buscar
    private void tvBuscarPorTipo() {
        String tipoBusqueda = (String) tvCmbTipoExobot.getSelectedItem();
        ArrayList<tvEXOBOT> filtrados = new ArrayList<>();
        
        for (tvEXOBOT bot : tvListaRobots) {
            if (bot.tvGetTipo().equalsIgnoreCase(tipoBusqueda)) {
                filtrados.add(bot);
            }
        }
        tvMostrarGrilla(filtrados); // Muestra solo los encontrados
    }

    private void tvEntrenarRobot() {
        int fila = tvTablaExobots.getSelectedRow();
        if (fila >= 0) {
            int id = (int) tvTablaExobots.getValueAt(fila, 0);
            for (tvEXOBOT bot : tvListaRobots) {
                if (bot.tvGetId() == id) {
                    // Llama a la lógica de negocio (Expertos aleatorios, BioSensor, etc.)
                    if(bot.tvEntrenar()) {
                        JOptionPane.showMessageDialog(this, "Entrenamiento completado.");
                        tvMostrarGrilla(tvListaRobots); // Refresca para ver el "SI"
                    }
                    return;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un robot de la tabla.");
        }
    }

    private void tvAccionRobot() {
        int fila = tvTablaExobots.getSelectedRow();
        if (fila >= 0) {
            // Lógica similar a entrenar pero llamando a tvAccionArma
             JOptionPane.showMessageDialog(this, "¡Pium Pium! (Implementar lógica completa)");
             // Aquí llamarías a bot.tvAccionArma(...) leyendo del archivo
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un robot.");
        }
    }

    // Refresca la tabla visualmente
    private void tvMostrarGrilla(ArrayList<tvEXOBOT> lista) {
        tvModeloTabla.setRowCount(0);
        for (tvEXOBOT bot : lista) {
            tvModeloTabla.addRow(new Object[]{
                bot.tvGetId(),
                bot.tvGetTipo(),
                bot.tvGetEntrenado(),
                bot.tvGetNroAccion()
            });
        }
    }
}