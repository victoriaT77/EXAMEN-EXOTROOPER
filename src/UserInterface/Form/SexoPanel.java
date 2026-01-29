package UserInterface.Form;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import DataAccess.tvSexoDAO;
import DataAccess.DTO.tvSexoDTO;
import Infrastucture.Resource.IAStyle;

public class SexoPanel extends JPanel {

    private JTable tblSexo;
    private DefaultTableModel model;
    private JButton btnRefrescar;

    public SexoPanel() {

        setLayout(new BorderLayout(10, 10));
        setBackground(IAStyle.COLOR_BACKGROUND);
        setBorder(IAStyle.createBorderRect());

        // ---------- Modelo de tabla ----------
        model = new DefaultTableModel(
            new Object[]{"ID", "Nombre", "Descripción"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // ---------- Tabla ----------
        tblSexo = new JTable(model);
        tblSexo.setFont(IAStyle.FONT);
        tblSexo.setRowHeight(24);
        tblSexo.setGridColor(IAStyle.COLOR_BORDER);
        tblSexo.setSelectionBackground(new Color(220, 220, 220));
        tblSexo.setSelectionForeground(Color.BLACK);

        JTableHeader header = tblSexo.getTableHeader();
        header.setFont(IAStyle.FONT_BOLD);
        header.setForeground(IAStyle.COLOR_FONT);

        JScrollPane scroll = new JScrollPane(tblSexo);
        scroll.setBorder(IAStyle.createBorderRect());

        add(scroll, BorderLayout.CENTER);

        // ---------- Botón ----------
        btnRefrescar = new JButton("Refrescar");
        btnRefrescar.setFont(IAStyle.FONT_BOLD);
        btnRefrescar.setForeground(IAStyle.COLOR_FONT);
        btnRefrescar.setCursor(IAStyle.CURSOR_HAND);
        btnRefrescar.setFocusPainted(false);
        btnRefrescar.setBorder(IAStyle.createBorderRect());

        JPanel pnlBottom = new JPanel();
        pnlBottom.setBackground(IAStyle.COLOR_BACKGROUND);
        pnlBottom.add(btnRefrescar);

        add(pnlBottom, BorderLayout.SOUTH);

        btnRefrescar.addActionListener(e -> cargarDatos());

        cargarDatos();
    }

    private void cargarDatos() {
        try {
            model.setRowCount(0);

            tvSexoDAO dao = new tvSexoDAO();
            List<tvSexoDTO> lista = dao.readAll();

            for (tvSexoDTO s : lista) {
                model.addRow(new Object[]{
                    s.getIdCatalogo(),
                    s.getNombre(),
                    s.getDescripcion()
                });
            }

        } catch (Exception e) {
            IAStyle.showError("Error cargando Sexo\n" + e.getMessage());
        }
    }
}
