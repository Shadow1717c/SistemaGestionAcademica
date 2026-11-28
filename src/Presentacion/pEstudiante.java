package Presentacion;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import Logica.Estudiante;

public class pEstudiante extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCi;
    private JTextField txtGrado;
    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pEstudiante() {
        setTitle("Gestion de Estudiantes");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 720, 480);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 20);
        contentPane.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 180, 22);
        contentPane.add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(310, 20, 80, 20);
        contentPane.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(390, 20, 180, 22);
        contentPane.add(txtApellido);

        JLabel lblCi = new JLabel("CI:");
        lblCi.setBounds(20, 55, 80, 20);
        contentPane.add(lblCi);

        txtCi = new JTextField();
        txtCi.setBounds(100, 55, 180, 22);
        contentPane.add(txtCi);

        JLabel lblGrado = new JLabel("Grado:");
        lblGrado.setBounds(310, 55, 80, 20);
        contentPane.add(lblGrado);

        txtGrado = new JTextField();
        txtGrado.setBounds(390, 55, 180, 22);
        contentPane.add(txtGrado);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 95, 100, 25);
        btnGuardar.addActionListener(e -> guardarEstudiante());
        contentPane.add(btnGuardar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(130, 95, 105, 25);
        btnActualizar.addActionListener(e -> actualizarEstudiante());
        contentPane.add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(245, 95, 100, 25);
        btnEliminar.addActionListener(e -> eliminarEstudiante());
        contentPane.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(355, 95, 95, 25);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        contentPane.add(btnLimpiar);

        JButton btnRespaldo = new JButton("Respaldo Binario");
        btnRespaldo.setBounds(530, 95, 155, 25);
        btnRespaldo.addActionListener(e -> respaldar());
        contentPane.add(btnRespaldo);

        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setBounds(20, 140, 60, 20);
        contentPane.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setBounds(80, 140, 220, 22);
        contentPane.add(txtBuscar);

        JButton btnBuscar = new JButton("Filtrar");
        btnBuscar.setBounds(310, 139, 90, 24);
        btnBuscar.addActionListener(e -> cargarTabla(txtBuscar.getText().trim()));
        contentPane.add(btnBuscar);

        modelo = new DefaultTableModel(new Object[] { "ID", "Nombre", "Apellido", "CI", "Grado" }, 0) {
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
                    txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                    txtApellido.setText(modelo.getValueAt(fila, 2).toString());
                    txtCi.setText(modelo.getValueAt(fila, 3).toString());
                    txtGrado.setText(modelo.getValueAt(fila, 4).toString());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 175, 665, 245);
        contentPane.add(scroll);

        cargarTabla("");
    }

    private void cargarTabla(String filtro) {
        modelo.setRowCount(0);
        Estudiante est = new Estudiante();
        ArrayList<Estudiante> lista = est.listar(filtro);
        for (Estudiante item : lista) {
            modelo.addRow(new Object[] {
                item.getIdEstudiante(),
                item.getNombre(),
                item.getApellido(),
                item.getCi(),
                item.getGrado()
            });
        }
    }

    private void guardarEstudiante() {
        try {
            Estudiante est = new Estudiante();
            est.setNombre(txtNombre.getText().trim());
            est.setApellido(txtApellido.getText().trim());
            est.setCi(txtCi.getText().trim());
            est.setGrado(txtGrado.getText().trim());
            if (est.guardar()) {
                JOptionPane.showMessageDialog(this, "Estudiante registrado correctamente.");
                limpiarCampos();
                cargarTabla("");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar. Verifique que el CI no este duplicado.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarEstudiante() {
        try {
            Estudiante est = new Estudiante(idSeleccionado, txtNombre.getText().trim(),
                    txtApellido.getText().trim(), txtCi.getText().trim(), txtGrado.getText().trim());
            if (est.actualizar()) {
                JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente.");
                limpiarCampos();
                cargarTabla("");
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar estudiante.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarEstudiante() {
        if (idSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.");
            return;
        }
        Estudiante est = new Estudiante();
        if (est.eliminar(idSeleccionado)) {
            JOptionPane.showMessageDialog(this, "Estudiante eliminado.");
            limpiarCampos();
            cargarTabla("");
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar estudiante.");
        }
    }

    private void respaldar() {
        Estudiante est = new Estudiante();
        if (est.respaldarBinario()) {
            JOptionPane.showMessageDialog(this, "Respaldo guardado en respaldo_estudiantes.dat");
        } else {
            JOptionPane.showMessageDialog(this, "Error al generar respaldo binario.");
        }
    }

    private void limpiarCampos() {
        idSeleccionado = 0;
        txtNombre.setText("");
        txtApellido.setText("");
        txtCi.setText("");
        txtGrado.setText("");
    }
}