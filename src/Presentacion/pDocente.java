package Presentacion;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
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

public class pDocente extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCi;
    private JTextField txtEspecialidad;
    private JTextField txtBuscar;
    private JLabel lblTotal;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pDocente() {
        setTitle("Gestion de Docentes - Nivel Secundaria");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 820, 560);
        contentPane = new JPanel(null);
        contentPane.setBackground(TemaUI.FONDO);
        setContentPane(contentPane);

        JButton btnAyuda = new JButton("? Ayuda");
        btnAyuda.addActionListener(e -> mostrarAyuda());
        contentPane.add(TemaUI.crearEncabezado(
                "GESTION DE DOCENTES",
                "Administracion del plantel docente y especialidades de Secundaria",
                820, btnAyuda));

        JPanel panelForm = new JPanel(null);
        panelForm.setBackground(TemaUI.TARJETA);
        panelForm.setBorder(BorderFactory.createLineBorder(TemaUI.GRIS_CLARO, 1));
        panelForm.setBounds(20, 75, 765, 145);
        contentPane.add(panelForm);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(TemaUI.FUENTE_LABEL);
        lblNombre.setBounds(15, 16, 80, 22);
        panelForm.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setFont(TemaUI.FUENTE_TEXTO);
        txtNombre.setBounds(105, 15, 235, 26);
        panelForm.add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(TemaUI.FUENTE_LABEL);
        lblApellido.setBounds(370, 16, 80, 22);
        panelForm.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setFont(TemaUI.FUENTE_TEXTO);
        txtApellido.setBounds(465, 15, 280, 26);
        panelForm.add(txtApellido);

        JLabel lblCi = new JLabel("CI:");
        lblCi.setFont(TemaUI.FUENTE_LABEL);
        lblCi.setBounds(15, 56, 80, 22);
        panelForm.add(lblCi);

        txtCi = new JTextField();
        txtCi.setFont(TemaUI.FUENTE_TEXTO);
        txtCi.setBounds(105, 55, 235, 26);
        panelForm.add(txtCi);

        JLabel lblEsp = new JLabel("Especialidad:");
        lblEsp.setFont(TemaUI.FUENTE_LABEL);
        lblEsp.setBounds(370, 56, 90, 22);
        panelForm.add(lblEsp);

        txtEspecialidad = new JTextField();
        txtEspecialidad.setFont(TemaUI.FUENTE_TEXTO);
        txtEspecialidad.setBounds(465, 55, 280, 26);
        panelForm.add(txtEspecialidad);

        JButton btnGuardar = new JButton("Guardar");
        TemaUI.estiloBoton(btnGuardar, TemaUI.EXITO);
        btnGuardar.setBounds(15, 100, 110, 30);
        btnGuardar.addActionListener(e -> guardarDocente());
        panelForm.add(btnGuardar);

        JButton btnActualizar = new JButton("Actualizar");
        TemaUI.estiloBoton(btnActualizar, TemaUI.SECUNDARIO);
        btnActualizar.setBounds(135, 100, 115, 30);
        btnActualizar.addActionListener(e -> actualizarDocente());
        panelForm.add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        TemaUI.estiloBoton(btnEliminar, TemaUI.PELIGRO);
        btnEliminar.setBounds(260, 100, 110, 30);
        btnEliminar.addActionListener(e -> eliminarDocente());
        panelForm.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        TemaUI.estiloBoton(btnLimpiar, TemaUI.NEUTRO);
        btnLimpiar.setBounds(380, 100, 100, 30);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        panelForm.add(btnLimpiar);

        JLabel lblBuscar = new JLabel("Buscar (Nombre/Especialidad):");
        lblBuscar.setFont(TemaUI.FUENTE_LABEL);
        lblBuscar.setBounds(20, 236, 190, 22);
        contentPane.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setFont(TemaUI.FUENTE_TEXTO);
        txtBuscar.setBounds(215, 234, 220, 26);
        contentPane.add(txtBuscar);

        JButton btnBuscar = new JButton("Buscar");
        TemaUI.estiloBoton(btnBuscar, TemaUI.SECUNDARIO);
        btnBuscar.setBounds(445, 234, 95, 26);
        btnBuscar.addActionListener(e -> cargarTabla(txtBuscar.getText().trim()));
        contentPane.add(btnBuscar);

        lblTotal = new JLabel("Total docentes: 0");
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTotal.setFont(TemaUI.FUENTE_LABEL);
        lblTotal.setForeground(TemaUI.PRIMARIO);
        lblTotal.setBounds(560, 236, 225, 22);
        contentPane.add(lblTotal);

        modelo = new DefaultTableModel(new Object[] { "ID", "Nombre", "Apellido", "CI", "Especialidad" }, 0) {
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
                    txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                    txtApellido.setText(modelo.getValueAt(fila, 2).toString());
                    txtCi.setText(modelo.getValueAt(fila, 3).toString());
                    txtEspecialidad.setText(modelo.getValueAt(fila, 4).toString());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 272, 765, 235);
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
        lblTotal.setText("Total mostrados: " + lista.size());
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
                JOptionPane.showMessageDialog(this, "No se pudo registrar. Verifique que el CI no este duplicado.");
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
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar al docente seleccionado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Docente doc = new Docente();
            if (doc.eliminar(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Docente eliminado.");
                limpiarCampos();
                cargarTabla("");
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar docente.");
            }
        }
    }

    private void limpiarCampos() {
        idSeleccionado = 0;
        txtNombre.setText("");
        txtApellido.setText("");
        txtCi.setText("");
        txtEspecialidad.setText("");
    }

    private void mostrarAyuda() {
        String msg = "AYUDA - GESTION DE DOCENTES:\n\n"
                + "- Para registrar: ingrese Nombre, Apellido, CI y Especialidad, luego presione Guardar.\n"
                + "- Para actualizar o eliminar: haga clic en una fila de la tabla para cargar los datos.\n"
                + "- Use el buscador para filtrar docentes por nombre, apellido o especialidad.";
        JOptionPane.showMessageDialog(this, msg, "Ayuda - Docentes", JOptionPane.INFORMATION_MESSAGE);
    }
}