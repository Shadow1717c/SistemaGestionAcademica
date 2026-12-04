package Presentacion;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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
import Logica.Materia;

public class pCalificacion extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JComboBox<String> cmbGrado;
    private JTextField txtBuscarEst;
    private JComboBox<Estudiante> cmbEstudiante;
    private JComboBox<Materia> cmbMateria;
    private JComboBox<String> cmbPeriodo;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;
    private JLabel lblInfoTabla;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pCalificacion() {
        setTitle("Registro de Calificaciones - Nivel Secundaria");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 860, 580);
        contentPane = new JPanel(null);
        contentPane.setBackground(TemaUI.FONDO);
        setContentPane(contentPane);

        JButton btnAyuda = new JButton("? Ayuda");
        btnAyuda.addActionListener(e -> mostrarAyuda());
        contentPane.add(TemaUI.crearEncabezado(
                "REGISTRO DE CALIFICACIONES",
                "Ingreso y consulta de notas por trimestre (rango valido: 0 a 100)",
                860, btnAyuda));

        JPanel panelForm = new JPanel(null);
        panelForm.setBackground(TemaUI.TARJETA);
        panelForm.setBorder(BorderFactory.createLineBorder(TemaUI.GRIS_CLARO, 1));
        panelForm.setBounds(20, 75, 805, 195);
        contentPane.add(panelForm);

        JLabel lblGrado = new JLabel("Curso:");
        lblGrado.setFont(TemaUI.FUENTE_LABEL);
        lblGrado.setBounds(15, 15, 50, 22);
        panelForm.add(lblGrado);

        cmbGrado = new JComboBox<>(new String[] {
            "Todos", "1ro Secundaria", "2do Secundaria", "3ro Secundaria",
            "4to Secundaria", "5to Secundaria", "6to Secundaria"
        });
        cmbGrado.setFont(TemaUI.FUENTE_TEXTO);
        cmbGrado.setBounds(70, 14, 145, 26);
        panelForm.add(cmbGrado);

        JLabel lblBuscar = new JLabel("Buscar Estudiante:");
        lblBuscar.setFont(TemaUI.FUENTE_LABEL);
        lblBuscar.setBounds(235, 15, 120, 22);
        panelForm.add(lblBuscar);

        txtBuscarEst = new JTextField();
        txtBuscarEst.setFont(TemaUI.FUENTE_TEXTO);
        txtBuscarEst.setBounds(358, 14, 210, 26);
        panelForm.add(txtBuscarEst);

        JButton btnBuscarEst = new JButton("Buscar");
        TemaUI.estiloBoton(btnBuscarEst, TemaUI.SECUNDARIO);
        btnBuscarEst.setBounds(580, 13, 95, 28);
        btnBuscarEst.addActionListener(e -> buscarEstudiantes());
        panelForm.add(btnBuscarEst);

        JLabel lblEst = new JLabel("Estudiante:");
        lblEst.setFont(TemaUI.FUENTE_LABEL);
        lblEst.setBounds(15, 58, 75, 22);
        panelForm.add(lblEst);

        cmbEstudiante = new JComboBox<>();
        cmbEstudiante.setFont(TemaUI.FUENTE_TEXTO);
        cmbEstudiante.setBounds(95, 57, 290, 26);
        panelForm.add(cmbEstudiante);

        JLabel lblMat = new JLabel("Materia:");
        lblMat.setFont(TemaUI.FUENTE_LABEL);
        lblMat.setBounds(410, 58, 60, 22);
        panelForm.add(lblMat);

        cmbMateria = new JComboBox<>();
        cmbMateria.setFont(TemaUI.FUENTE_TEXTO);
        cmbMateria.setBounds(475, 57, 310, 26);
        panelForm.add(cmbMateria);

        JLabel lblPer = new JLabel("Periodo:");
        lblPer.setFont(TemaUI.FUENTE_LABEL);
        lblPer.setBounds(15, 102, 75, 22);
        panelForm.add(lblPer);

        cmbPeriodo = new JComboBox<>(new String[] { "1er Trimestre", "2do Trimestre", "3er Trimestre" });
        cmbPeriodo.setFont(TemaUI.FUENTE_TEXTO);
        cmbPeriodo.setBounds(95, 101, 150, 26);
        panelForm.add(cmbPeriodo);

        JLabel lblN1 = new JLabel("Nota 1:");
        lblN1.setFont(TemaUI.FUENTE_LABEL);
        lblN1.setBounds(275, 102, 50, 22);
        panelForm.add(lblN1);

        txtNota1 = new JTextField();
        txtNota1.setFont(TemaUI.FUENTE_TEXTO);
        txtNota1.setBounds(330, 101, 70, 26);
        panelForm.add(txtNota1);

        JLabel lblN2 = new JLabel("Nota 2:");
        lblN2.setFont(TemaUI.FUENTE_LABEL);
        lblN2.setBounds(425, 102, 50, 22);
        panelForm.add(lblN2);

        txtNota2 = new JTextField();
        txtNota2.setFont(TemaUI.FUENTE_TEXTO);
        txtNota2.setBounds(480, 101, 70, 26);
        panelForm.add(txtNota2);

        JLabel lblN3 = new JLabel("Nota 3:");
        lblN3.setFont(TemaUI.FUENTE_LABEL);
        lblN3.setBounds(575, 102, 50, 22);
        panelForm.add(lblN3);

        txtNota3 = new JTextField();
        txtNota3.setFont(TemaUI.FUENTE_TEXTO);
        txtNota3.setBounds(630, 101, 70, 26);
        panelForm.add(txtNota3);

        JButton btnGuardar = new JButton("Guardar Nota");
        TemaUI.estiloBoton(btnGuardar, TemaUI.EXITO);
        btnGuardar.setBounds(15, 148, 135, 32);
        btnGuardar.addActionListener(e -> guardarCalificacion());
        panelForm.add(btnGuardar);

        JButton btnVerNotas = new JButton("Ver Notas del Estudiante");
        TemaUI.estiloBoton(btnVerNotas, TemaUI.PRIMARIO);
        btnVerNotas.setBounds(160, 148, 200, 32);
        btnVerNotas.addActionListener(e -> cargarTablaEstudiante());
        panelForm.add(btnVerNotas);

        JButton btnEliminar = new JButton("Eliminar Nota");
        TemaUI.estiloBoton(btnEliminar, TemaUI.PELIGRO);
        btnEliminar.setBounds(370, 148, 130, 32);
        btnEliminar.addActionListener(e -> eliminarCalificacion());
        panelForm.add(btnEliminar);

        lblInfoTabla = new JLabel("Seleccione un estudiante y trimestre para consultar sus notas");
        lblInfoTabla.setHorizontalAlignment(SwingConstants.RIGHT);
        lblInfoTabla.setFont(TemaUI.FUENTE_LABEL);
        lblInfoTabla.setForeground(TemaUI.PRIMARIO);
        lblInfoTabla.setBounds(20, 280, 805, 22);
        contentPane.add(lblInfoTabla);

        modelo = new DefaultTableModel(
            new Object[] { "ID", "Estudiante", "Materia", "Periodo", "N1", "N2", "N3", "Promedio", "Estado" }, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        TemaUI.estiloTabla(tabla);
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    idSeleccionado = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 306, 805, 220);
        contentPane.add(scroll);

        cargarMaterias();
        buscarEstudiantes();
        cargarTablaEstudiante();
    }

    private void cargarMaterias() {
        cmbMateria.removeAllItems();
        for (Materia m : new Materia().listar()) {
            cmbMateria.addItem(m);
        }
    }

    private void buscarEstudiantes() {
        String gradoSel = cmbGrado.getSelectedItem().toString();
        String grado = gradoSel.equals("Todos") ? "" : gradoSel;
        String texto = txtBuscarEst.getText().trim();
        cmbEstudiante.removeAllItems();
        for (Estudiante e : new Estudiante().listarPorGradoYFiltro(texto, grado)) {
            cmbEstudiante.addItem(e);
        }
        cargarTablaEstudiante();
    }

    private void cargarTablaEstudiante() {
        modelo.setRowCount(0);
        Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
        if (est == null) {
            lblInfoTabla.setText("No se encontraron estudiantes");
            return;
        }
        String periodo = cmbPeriodo.getSelectedItem().toString();
        ArrayList<Calificacion> lista = new Calificacion().obtenerBoletin(est.getIdEstudiante(), periodo);
        for (Calificacion c : lista) {
            modelo.addRow(new Object[] {
                c.getIdCalificacion(),
                c.getNombreEstudiante(),
                c.getNombreMateria(),
                c.getPeriodo(),
                c.getNota1(),
                c.getNota2(),
                c.getNota3(),
                c.getPromedio(),
                c.getEstado()
            });
        }
        lblInfoTabla.setText(est.getNombre() + " " + est.getApellido() + " | " + periodo + " (" + lista.size() + " materias registradas)");
    }

    private void guardarCalificacion() {
        try {
            Estudiante est = (Estudiante) cmbEstudiante.getSelectedItem();
            Materia mat = (Materia) cmbMateria.getSelectedItem();
            if (est == null || mat == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un estudiante y una materia.");
                return;
            }
            int n1 = Integer.parseInt(txtNota1.getText().trim());
            int n2 = Integer.parseInt(txtNota2.getText().trim());
            int n3 = Integer.parseInt(txtNota3.getText().trim());

            Calificacion cal = new Calificacion();
            cal.setIdEstudiante(est.getIdEstudiante());
            cal.setIdMateria(mat.getIdMateria());
            cal.setPeriodo(cmbPeriodo.getSelectedItem().toString());
            cal.setNota1(n1);
            cal.setNota2(n2);
            cal.setNota3(n3);

            if (cal.guardar()) {
                JOptionPane.showMessageDialog(this, "Calificacion registrada. Promedio: " + cal.getPromedio());
                txtNota1.setText("");
                txtNota2.setText("");
                txtNota3.setText("");
                cargarTablaEstudiante();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar calificacion en la base de datos.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo numeros enteros en las notas.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarCalificacion() {
        if (idSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una calificacion de la tabla.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar la calificacion seleccionada?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (new Calificacion().eliminar(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Calificacion eliminada.");
                idSeleccionado = 0;
                cargarTablaEstudiante();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar calificacion.");
            }
        }
    }

    private void mostrarAyuda() {
        String msg = "AYUDA - REGISTRO DE CALIFICACIONES:\n\n"
                + "1. Busque al estudiante por Curso o Nombre/CI y presione Buscar.\n"
                + "2. Elija la Materia y el Trimestre (1er y 2do ya tienen datos; puede registrar el 3er Trimestre).\n"
                + "3. Ingrese 3 notas enteras entre 0 y 100 y presione Guardar Nota.\n"
                + "4. Presione Ver Notas del Estudiante para ver las notas del trimestre seleccionado.";
        JOptionPane.showMessageDialog(this, msg, "Ayuda - Calificaciones", JOptionPane.INFORMATION_MESSAGE);
    }
}