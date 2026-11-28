package Presentacion;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import Logica.Calificacion;
import Logica.Estudiante;
import Logica.Materia;

public class pCalificacion extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JComboBox<Estudiante> cmbEstudiante;
    private JComboBox<Materia> cmbMateria;
    private JComboBox<String> cmbPeriodo;
    private JTextField txtNota1;
    private JTextField txtNota2;
    private JTextField txtNota3;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pCalificacion() {
        setTitle("Registro de Calificaciones");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 760, 480);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblEst = new JLabel("Estudiante:");
        lblEst.setBounds(20, 20, 80, 20);
        contentPane.add(lblEst);

        cmbEstudiante = new JComboBox<>();
        cmbEstudiante.setBounds(100, 19, 250, 24);
        contentPane.add(cmbEstudiante);

        JLabel lblMat = new JLabel("Materia:");
        lblMat.setBounds(380, 20, 70, 20);
        contentPane.add(lblMat);

        cmbMateria = new JComboBox<>();
        cmbMateria.setBounds(450, 19, 260, 24);
        contentPane.add(cmbMateria);

        JLabel lblPer = new JLabel("Periodo:");
        lblPer.setBounds(20, 60, 80, 20);
        contentPane.add(lblPer);

        cmbPeriodo = new JComboBox<>(new String[] { "1er Trimestre", "2do Trimestre", "3er Trimestre" });
        cmbPeriodo.setBounds(100, 59, 150, 24);
        contentPane.add(cmbPeriodo);

        JLabel lblN1 = new JLabel("Nota 1:");
        lblN1.setBounds(270, 60, 50, 20);
        contentPane.add(lblN1);

        txtNota1 = new JTextField();
        txtNota1.setBounds(320, 60, 60, 22);
        contentPane.add(txtNota1);

        JLabel lblN2 = new JLabel("Nota 2:");
        lblN2.setBounds(400, 60, 50, 20);
        contentPane.add(lblN2);

        txtNota2 = new JTextField();
        txtNota2.setBounds(450, 60, 60, 22);
        contentPane.add(txtNota2);

        JLabel lblN3 = new JLabel("Nota 3:");
        lblN3.setBounds(530, 60, 50, 20);
        contentPane.add(lblN3);

        txtNota3 = new JTextField();
        txtNota3.setBounds(580, 60, 60, 22);
        contentPane.add(txtNota3);

        JButton btnGuardar = new JButton("Guardar Nota");
        btnGuardar.setBounds(20, 100, 130, 26);
        btnGuardar.addActionListener(e -> guardarCalificacion());
        contentPane.add(btnGuardar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(160, 100, 100, 26);
        btnEliminar.addActionListener(e -> eliminarCalificacion());
        contentPane.add(btnEliminar);

        modelo = new DefaultTableModel(
            new Object[] { "ID", "Estudiante", "Materia", "Periodo", "N1", "N2", "N3", "Promedio", "Estado" }, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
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
        scroll.setBounds(20, 140, 700, 280);
        contentPane.add(scroll);

        cargarCombos();
        cargarTabla();
    }

    private void cargarCombos() {
        cmbEstudiante.removeAllItems();
        for (Estudiante e : new Estudiante().listar("")) {
            cmbEstudiante.addItem(e);
        }
        cmbMateria.removeAllItems();
        for (Materia m : new Materia().listar()) {
            cmbMateria.addItem(m);
        }
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Calificacion c : new Calificacion().listarTodas()) {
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
                cargarTabla();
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
        if (new Calificacion().eliminar(idSeleccionado)) {
            JOptionPane.showMessageDialog(this, "Calificacion eliminada.");
            idSeleccionado = 0;
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar calificacion.");
        }
    }
}
