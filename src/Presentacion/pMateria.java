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
import Logica.Docente;
import Logica.Materia;

public class pMateria extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<Docente> cmbDocente;
    private JLabel lblTotal;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pMateria() {
        setTitle("Gestion de Materias - Nivel Secundaria");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 760, 520);
        contentPane = new JPanel(null);
        contentPane.setBackground(TemaUI.FONDO);
        setContentPane(contentPane);

        JButton btnAyuda = new JButton("? Ayuda");
        btnAyuda.addActionListener(e -> mostrarAyuda());
        contentPane.add(TemaUI.crearEncabezado(
                "GESTION DE MATERIAS",
                "Plan curricular de asignaturas de Secundaria y asignacion docente",
                760, btnAyuda));

        JPanel panelForm = new JPanel(null);
        panelForm.setBackground(TemaUI.TARJETA);
        panelForm.setBorder(BorderFactory.createLineBorder(TemaUI.GRIS_CLARO, 1));
        panelForm.setBounds(20, 75, 705, 115);
        contentPane.add(panelForm);

        JLabel lblCodigo = new JLabel("Codigo:");
        lblCodigo.setFont(TemaUI.FUENTE_LABEL);
        lblCodigo.setBounds(15, 18, 65, 22);
        panelForm.add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setFont(TemaUI.FUENTE_TEXTO);
        txtCodigo.setBounds(85, 17, 150, 26);
        panelForm.add(txtCodigo);

        JLabel lblNombre = new JLabel("Nombre Materia:");
        lblNombre.setFont(TemaUI.FUENTE_LABEL);
        lblNombre.setBounds(260, 18, 110, 22);
        panelForm.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setFont(TemaUI.FUENTE_TEXTO);
        txtNombre.setBounds(375, 17, 310, 26);
        panelForm.add(txtNombre);

        JLabel lblDocente = new JLabel("Docente:");
        lblDocente.setFont(TemaUI.FUENTE_LABEL);
        lblDocente.setBounds(15, 64, 65, 22);
        panelForm.add(lblDocente);

        cmbDocente = new JComboBox<>();
        cmbDocente.setFont(TemaUI.FUENTE_TEXTO);
        cmbDocente.setBounds(85, 63, 330, 26);
        panelForm.add(cmbDocente);

        JButton btnGuardar = new JButton("Guardar");
        TemaUI.estiloBoton(btnGuardar, TemaUI.EXITO);
        btnGuardar.setBounds(435, 61, 115, 30);
        btnGuardar.addActionListener(e -> guardarMateria());
        panelForm.add(btnGuardar);

        JButton btnEliminar = new JButton("Eliminar");
        TemaUI.estiloBoton(btnEliminar, TemaUI.PELIGRO);
        btnEliminar.setBounds(565, 61, 120, 30);
        btnEliminar.addActionListener(e -> eliminarMateria());
        panelForm.add(btnEliminar);

        lblTotal = new JLabel("Total materias: 0");
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTotal.setFont(TemaUI.FUENTE_LABEL);
        lblTotal.setForeground(TemaUI.PRIMARIO);
        lblTotal.setBounds(480, 200, 245, 22);
        contentPane.add(lblTotal);

        modelo = new DefaultTableModel(new Object[] { "ID", "Codigo", "Materia", "Docente Asignado" }, 0) {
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
        scroll.setBounds(20, 226, 705, 240);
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
        ArrayList<Materia> lista = mat.listar();
        for (Materia m : lista) {
            modelo.addRow(new Object[] {
                m.getIdMateria(),
                m.getCodigo(),
                m.getNombre(),
                m.getNombreDocente()
            });
        }
        lblTotal.setText("Total materias: " + lista.size());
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
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar la materia seleccionada?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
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

    private void mostrarAyuda() {
        String msg = "AYUDA - GESTION DE MATERIAS:\n\n"
                + "- Para crear una materia: ingrese un codigo unico (ej. LIT-SEC), el nombre y elija un docente.\n"
                + "- Para eliminar: seleccione una materia de la tabla y presione Eliminar.\n"
                + "- El sistema cuenta con las 14 asignaturas base de Secundaria.";
        JOptionPane.showMessageDialog(this, msg, "Ayuda - Materias", JOptionPane.INFORMATION_MESSAGE);
    }
}