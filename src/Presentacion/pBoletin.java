package Presentacion;

import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import Logica.Calificacion;
import Logica.Estudiante;

public class pBoletin extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JComboBox<String> cmbGrado;
    private JTextField txtBuscarEst;
    private JLabel lblCoincidencias;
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
        setBounds(100, 100, 840, 540);
        contentPane = new JPanel(null);
        contentPane.setBackground(TemaUI.FONDO);
        setContentPane(contentPane);

        JButton btnAyuda = new JButton("? Ayuda");
        btnAyuda.addActionListener(e -> mostrarAyuda());
        contentPane.add(TemaUI.crearEncabezado(
                "BOLETIN DE CALIFICACIONES",
                "Consulta de notas por estudiante y trimestre con exportacion a texto (.txt)",
                840, btnAyuda));

        JPanel panelFiltro = new JPanel(null);
        panelFiltro.setBackground(TemaUI.TARJETA);
        panelFiltro.setBorder(BorderFactory.createLineBorder(TemaUI.GRIS_CLARO, 1));
        panelFiltro.setBounds(20, 75, 785, 112);
        contentPane.add(panelFiltro);

        JLabel lblGrado = new JLabel("Curso:");
        lblGrado.setFont(TemaUI.FUENTE_LABEL);
        lblGrado.setBounds(15, 16, 50, 22);
        panelFiltro.add(lblGrado);

        cmbGrado = new JComboBox<>(new String[] {
            "Todos", "1ro Secundaria", "2do Secundaria", "3ro Secundaria",
            "4to Secundaria", "5to Secundaria", "6to Secundaria"
        });
        cmbGrado.setFont(TemaUI.FUENTE_TEXTO);
        cmbGrado.setBounds(65, 15, 145, 26);
        panelFiltro.add(cmbGrado);

        JLabel lblBuscar = new JLabel("Buscar (Nombre/CI):");
        lblBuscar.setFont(TemaUI.FUENTE_LABEL);
        lblBuscar.setBounds(225, 16, 130, 22);
        panelFiltro.add(lblBuscar);

        txtBuscarEst = new JTextField();
        txtBuscarEst.setFont(TemaUI.FUENTE_TEXTO);
        txtBuscarEst.setBounds(358, 15, 195, 26);
        panelFiltro.add(txtBuscarEst);

        JButton btnBuscarEst = new JButton("Buscar");
        TemaUI.estiloBoton(btnBuscarEst, TemaUI.SECUNDARIO);
        btnBuscarEst.setBounds(565, 14, 95, 28);
        btnBuscarEst.addActionListener(e -> buscarEstudiantes());
        panelFiltro.add(btnBuscarEst);

        lblCoincidencias = new JLabel("0 encontrados");
        lblCoincidencias.setHorizontalAlignment(SwingConstants.RIGHT);
        lblCoincidencias.setFont(TemaUI.FUENTE_SUBTITULO);
        lblCoincidencias.setForeground(TemaUI.PRIMARIO);
        lblCoincidencias.setBounds(665, 16, 105, 22);
        panelFiltro.add(lblCoincidencias);

        JLabel lblEst = new JLabel("Estudiante:");
        lblEst.setFont(TemaUI.FUENTE_LABEL);
        lblEst.setBounds(15, 64, 75, 22);
        panelFiltro.add(lblEst);

        cmbEstudiante = new JComboBox<>();
        cmbEstudiante.setFont(TemaUI.FUENTE_TEXTO);
        cmbEstudiante.setBounds(92, 63, 285, 26);
        panelFiltro.add(cmbEstudiante);

        JLabel lblPer = new JLabel("Periodo:");
        lblPer.setFont(TemaUI.FUENTE_LABEL);
        lblPer.setBounds(395, 64, 60, 22);
        panelFiltro.add(lblPer);

        cmbPeriodo = new JComboBox<>(new String[] { "1er Trimestre", "2do Trimestre", "3er Trimestre" });
        cmbPeriodo.setFont(TemaUI.FUENTE_TEXTO);
        cmbPeriodo.setBounds(455, 63, 145, 26);
        panelFiltro.add(cmbPeriodo);

        JButton btnGenerar = new JButton("Ver Boletin");
        TemaUI.estiloBoton(btnGenerar, TemaUI.PRIMARIO);
        btnGenerar.setBounds(615, 62, 155, 28);
        btnGenerar.addActionListener(e -> generarBoletin());
        panelFiltro.add(btnGenerar);

        modelo = new DefaultTableModel(
            new Object[] { "Materia", "Nota 1", "Nota 2", "Nota 3", "Promedio", "Estado" }, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        TemaUI.estiloTabla(tabla);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 202, 785, 238);
        contentPane.add(scroll);

        lblResumen = new JLabel("Promedio General: 0.00");
        lblResumen.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblResumen.setForeground(TemaUI.PRIMARIO);
        lblResumen.setBounds(20, 455, 520, 28);
        contentPane.add(lblResumen);

        JButton btnExportar = new JButton("Exportar Boletin (.txt)");
        TemaUI.estiloBoton(btnExportar, TemaUI.EXITO);
        btnExportar.setBounds(585, 453, 220, 32);
        btnExportar.addActionListener(e -> exportarBoletin());
        contentPane.add(btnExportar);

        buscarEstudiantes();
    }

    private void buscarEstudiantes() {
        String gradoSel = cmbGrado.getSelectedItem().toString();
        String grado = gradoSel.equals("Todos") ? "" : gradoSel;
        String texto = txtBuscarEst.getText().trim();

        ArrayList<Estudiante> lista = new Estudiante().listarPorGradoYFiltro(texto, grado);
        cmbEstudiante.removeAllItems();
        for (Estudiante e : lista) {
            cmbEstudiante.addItem(e);
        }
        lblCoincidencias.setText(lista.size() + " encontrados");

        if (lista.isEmpty()) {
            modelo.setRowCount(0);
            ultimasNotas.clear();
            lblResumen.setText("Promedio General: 0.00");
        }
    }

    private void generarBoletin() {
        Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
        if (est == null) {
            JOptionPane.showMessageDialog(this, "No hay ningun estudiante seleccionado.");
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
        String estadoGeneral = ultimasNotas.isEmpty() ? "-" : (promGeneral >= 51.0 ? "APROBADO" : "REPROBADO");
        lblResumen.setText("Promedio General (" + periodo + "): " + promGeneral + "  |  " + estadoGeneral);
    }

    private void exportarBoletin() {
        Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
        if (est == null || ultimasNotas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero genere un boletin con calificaciones.");
            return;
        }
        String periodo = cmbPeriodo.getSelectedItem().toString();
        StringBuilder sb = new StringBuilder();
        sb.append("========================================================\n");
        sb.append("              BOLETIN DE CALIFICACIONES                 \n");
        sb.append("========================================================\n");
        sb.append("Estudiante: ").append(est.getNombre()).append(" ").append(est.getApellido()).append("\n");
        sb.append("CI: ").append(est.getCi()).append(" | Grado: ").append(est.getGrado()).append("\n");
        sb.append("Periodo: ").append(periodo).append("\n");
        sb.append("--------------------------------------------------------\n");

        double suma = 0;
        for (Calificacion c : ultimasNotas) {
            sb.append(String.format("%-26s N1:%-3d N2:%-3d N3:%-3d Prom:%6.2f (%s)\n",
                c.getNombreMateria(), c.getNota1(), c.getNota2(), c.getNota3(), c.getPromedio(), c.getEstado()));
            suma += c.getPromedio();
        }
        double promGeneral = Math.round((suma / ultimasNotas.size()) * 100.0) / 100.0;
        sb.append("--------------------------------------------------------\n");
        sb.append("PROMEDIO GENERAL: ").append(promGeneral).append("\n");

        String nombreArchivo = "Boletin_" + est.getCi() + "_" + periodo.replace(" ", "_") + ".txt";
        if (new Calificacion().exportarBoletinTxt(nombreArchivo, sb.toString())) {
            JOptionPane.showMessageDialog(this, "Boletin exportado exitosamente como " + nombreArchivo);
        } else {
            JOptionPane.showMessageDialog(this, "Error al exportar boletin.");
        }
    }

    private void mostrarAyuda() {
        String msg = "AYUDA - BOLETIN POR PERIODO:\n\n"
                + "1. Filtre por Curso y/o escriba Nombre, Apellido o CI y presione Buscar.\n"
                + "2. Seleccione al estudiante en la lista desplegable y elija el Trimestre.\n"
                + "3. Presione Ver Boletin para visualizar sus 14 materias y su promedio general.\n"
                + "4. Use Exportar Boletin (.txt) para generar el archivo de reporte.";
        JOptionPane.showMessageDialog(this, msg, "Ayuda - Boletin", JOptionPane.INFORMATION_MESSAGE);
    }
}