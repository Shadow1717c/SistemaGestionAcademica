package Presentacion;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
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
import Logica.Docente;
import Logica.Materia;

public class pMateria extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<Docente> cmbDocente;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pMateria() {
        setTitle("Gestion de Materias");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 650, 440);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblCodigo = new JLabel("Codigo:");
        lblCodigo.setBounds(20, 20, 80, 20);
        contentPane.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(100, 20, 150, 22);
        contentPane.add(txtCodigo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(280, 20, 80, 20);
        contentPane.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(360, 20, 240, 22);
        contentPane.add(txtNombre);

        JLabel lblDocente = new JLabel("Docente:");
        lblDocente.setBounds(20, 58, 80, 20);
        contentPane.add(lblDocente);

        cmbDocente = new JComboBox<>();
        cmbDocente.setBounds(100, 57, 280, 24);
        contentPane.add(cmbDocente);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(400, 56, 95, 25);
        btnGuardar.addActionListener(e -> guardarMateria());
        contentPane.add(btnGuardar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(505, 56, 95, 25);
        btnEliminar.addActionListener(e -> eliminarMateria());
        contentPane.add(btnEliminar);

        modelo = new DefaultTableModel(new Object[] { "ID", "Codigo", "Materia", "Docente Asignado" }, 0) {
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
        scroll.setBounds(20, 105, 585, 275);
        contentPane.add(scroll);

        cargarDocentes();
        cargarTabla();
    }

    private void cargarDocentes() {
        cmbDocente.removeAllItems();
        Docente doc = new Docente();
        ArrayList<Docente> lista = doc.listar("");
        for (Docente d : lista) {
            cmbDocente.addItem(d);
        }
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        Materia mat = new Materia();
        for (Materia m : mat.listar()) {
            modelo.addRow(new Object[] {
                m.getIdMateria(),
                m.getCodigo(),
                m.getNombre(),
                m.getNombreDocente()
            });
        }
    }

    private void guardarMateria() {
        try {
            Docente seleccionado = (Docente) cmbDocente.getSelectedItem();
            if (seleccionado == null) {
                JOptionPane.showMessageDialog(this, "Debe registrar al menos un docente primero.");
                return;
            }
            Materia mat = new Materia();
            mat.setCodigo(txtCodigo.getText().trim());
            mat.setNombre(txtNombre.getText().trim());
            mat.setIdDocente(seleccionado.getIdDocente());
            if (mat.guardar()) {
                JOptionPane.showMessageDialog(this, "Materia registrada correctamente.");
                txtCodigo.setText("");
                txtNombre.setText("");
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar. Verifique que el codigo no este repetido.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarMateria() {
        if (idSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una materia de la tabla.");
            return;
        }
        Materia mat = new Materia();
        if (mat.eliminar(idSeleccionado)) {
            JOptionPane.showMessageDialog(this, "Materia eliminada.");
            idSeleccionado = 0;
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar materia.");
        }
    }
}