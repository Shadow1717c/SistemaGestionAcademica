package Presentacion;

import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import Logica.Calificacion;
import Logica.Estudiante;

public class pBoletin extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JComboBox<Estudiante> cmbEstudiante;
    private JComboBox<String> cmbPeriodo;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblResumen;
    private ArrayList<Calificacion> ultimasNotas = new ArrayList<>();

    public pBoletin() {
        setTitle("Boletin de Calificaciones por Periodo");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 700, 440);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblEst = new JLabel("Estudiante:");
        lblEst.setBounds(20, 20, 80, 20);
        contentPane.add(lblEst);

        cmbEstudiante = new JComboBox<>();
        cmbEstudiante.setBounds(100, 19, 230, 24);
        contentPane.add(cmbEstudiante);

        JLabel lblPer = new JLabel("Periodo:");
        lblPer.setBounds(350, 20, 60, 20);
        contentPane.add(lblPer);

        cmbPeriodo = new JComboBox<>(new String[] { "1er Trimestre", "2do Trimestre", "3er Trimestre" });
        cmbPeriodo.setBounds(410, 19, 130, 24);
        contentPane.add(cmbPeriodo);

        JButton btnGenerar = new JButton("Ver Boletin");
        btnGenerar.setBounds(555, 18, 110, 26);
        btnGenerar.addActionListener(e -> generarBoletin());
        contentPane.add(btnGenerar);

        modelo = new DefaultTableModel(
            new Object[] { "Materia", "Nota 1", "Nota 2", "Nota 3", "Promedio", "Estado" }, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 65, 645, 260);
        contentPane.add(scroll);

        lblResumen = new JLabel("Promedio General: 0.00");
        lblResumen.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblResumen.setBounds(20, 345, 350, 25);
        contentPane.add(lblResumen);

        JButton btnExportar = new JButton("Exportar Boletin (.txt)");
        btnExportar.setBounds(475, 345, 190, 28);
        btnExportar.addActionListener(e -> exportarBoletin());
        contentPane.add(btnExportar);

        cargarEstudiantes();
    }

    private void cargarEstudiantes() {
        cmbEstudiante.removeAllItems();
        for (Estudiante e : new Estudiante().listar("")) {
            cmbEstudiante.addItem(e);
        }
    }

    private void generarBoletin() {
        Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
        if (est == null) {
            return;
        }
        String periodo = cmbPeriodo.getSelectedItem().toString();
        modelo.setRowCount(0);
        ultimasNotas = new Calificacion().obtenerBoletin(est.getIdEstudiante(), periodo);

        double suma = 0;
        for (Calificacion c : ultimasNotas) {
            modelo.addRow(new Object[] {
                c.getNombreMateria(),
                c.getNota1(),
                c.getNota2(),
                c.getNota3(),
                c.getPromedio(),
                c.getEstado()
            });
            suma += c.getPromedio();
        }

        double promGeneral = ultimasNotas.isEmpty() ? 0.0 : Math.round((suma / ultimasNotas.size()) * 100.0) / 100.0;
        lblResumen.setText("Promedio General (" + periodo + "): " + promGeneral);
    }

    private void exportarBoletin() {
        Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
        if (est == null || ultimasNotas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero genere un boletin con calificaciones.");
            return;
        }
        String periodo = cmbPeriodo.getSelectedItem().toString();
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("       BOLETIN DE CALIFICACIONES        \n");
        sb.append("========================================\n");
        sb.append("Estudiante: ").append(est.getNombre()).append(" ").append(est.getApellido()).append("\n");
        sb.append("CI: ").append(est.getCi()).append(" | Grado: ").append(est.getGrado()).append("\n");
        sb.append("Periodo: ").append(periodo).append("\n");
        sb.append("----------------------------------------\n");

        double suma = 0;
        for (Calificacion c : ultimasNotas) {
            sb.append(String.format("%-18s N1:%-3d N2:%-3d N3:%-3d Prom:%.2f (%s)\n",
                c.getNombreMateria(), c.getNota1(), c.getNota2(), c.getNota3(), c.getPromedio(), c.getEstado()));
            suma += c.getPromedio();
        }
        double promGeneral = Math.round((suma / ultimasNotas.size()) * 100.0) / 100.0;
        sb.append("----------------------------------------\n");
        sb.append("PROMEDIO GENERAL: ").append(promGeneral).append("\n");

        String nombreArchivo = "Boletin_" + est.getCi() + ".txt";
        if (new Calificacion().exportarBoletinTxt(nombreArchivo, sb.toString())) {
            JOptionPane.showMessageDialog(this, "Boletin exportado exitosamente como " + nombreArchivo);
        } else {
            JOptionPane.showMessageDialog(this, "Error al exportar boletin.");
        }
    }
}