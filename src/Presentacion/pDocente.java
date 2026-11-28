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
import Logica.Docente;

public class pDocente extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCi;
    private JTextField txtEspecialidad;
    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pDocente() {
        setTitle("Gestion de Docentes");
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
        txtApellido.setBounds(400, 20, 180, 22);
        contentPane.add(txtApellido);

        JLabel lblCi = new JLabel("CI:");
        lblCi.setBounds(20, 55, 80, 20);
        contentPane.add(lblCi);

        txtCi = new JTextField();
        txtCi.setBounds(100, 55, 180, 22);
        contentPane.add(txtCi);

        JLabel lblEsp = new JLabel("Especialidad:");
        lblEsp.setBounds(310, 55, 90, 20);
        contentPane.add(lblEsp);

        txtEspecialidad = new JTextField();
        txtEspecialidad.setBounds(400, 55, 180, 22);
        contentPane.add(txtEspecialidad);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(20, 95, 100, 25);
        btnGuardar.addActionListener(e -> guardarDocente());
        contentPane.add(btnGuardar);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.setBounds(130, 95, 105, 25);
        btnActualizar.addActionListener(e -> actualizarDocente());
        contentPane.add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(245, 95, 100, 25);
        btnEliminar.addActionListener(e -> eliminarDocente());
        contentPane.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(355, 95, 95, 25);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        contentPane.add(btnLimpiar);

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

        modelo = new DefaultTableModel(new Object[] { "ID", "Nombre", "Apellido", "CI", "Especialidad" }, 0) {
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
                    txtEspecialidad.setText(modelo.getValueAt(fila, 4).toString());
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
        Docente doc = new Docente();
        ArrayList<Docente> lista = doc.listar(filtro);
        for (Docente item : lista) {
            modelo.addRow(new Object[] {
                item.getIdDocente(),
                item.getNombre(),
                item.getApellido(),
                item.getCi(),
                item.getEspecialidad()
            });
        }
    }

    private void guardarDocente() {
        try {
            Docente doc = new Docente();
            doc.setNombre(txtNombre.getText().trim());
            doc.setApellido(txtApellido.getText().trim());
            doc.setCi(txtCi.getText().trim());
            doc.setEspecialidad(txtEspecialidad.getText().trim());
            if (doc.guardar()) {
                JOptionPane.showMessageDialog(this, "Docente registrado correctamente.");
                limpiarCampos();
                cargarTabla("");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo registrar. Verifique el CI.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarDocente() {
        try {
            Docente doc = new Docente(idSeleccionado, txtNombre.getText().trim(),
                    txtApellido.getText().trim(), txtCi.getText().trim(), txtEspecialidad.getText().trim());
            if (doc.actualizar()) {
                JOptionPane.showMessageDialog(this, "Docente actualizado correctamente.");
                limpiarCampos();
                cargarTabla("");
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar docente.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validacion", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarDocente() {
        if (idSeleccionado <= 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un docente de la tabla.");
            return;
        }
        Docente doc = new Docente();
        if (doc.eliminar(idSeleccionado)) {
            JOptionPane.showMessageDialog(this, "Docente eliminado.");
            limpiarCampos();
            cargarTabla("");
        } else {
            JOptionPane.showMessageDialog(this, "Error al eliminar docente.");
        }
    }

    private void limpiarCampos() {
        idSeleccionado = 0;
        txtNombre.setText("");
        txtApellido.setText("");
        txtCi.setText("");
        txtEspecialidad.setText("");
    }
}