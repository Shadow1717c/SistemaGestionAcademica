package Presentacion;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import Logica.Estudiante;

public class pEstudiante extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final String[] GRADOS = {
        "1ro Secundaria", "2do Secundaria", "3ro Secundaria",
        "4to Secundaria", "5to Secundaria", "6to Secundaria"
    };
    private static final String[] ETIQUETAS_FILTRO = {
        "Todos", "1ro Sec.", "2do Sec.", "3ro Sec.", "4to Sec.", "5to Sec.", "6to Sec."
    };

    private JPanel contentPane;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCi;
    private JTextField txtBuscar;
    private JLabel lblTotal;
    private JToggleButton[] botonesGrado = new JToggleButton[6];
    private ButtonGroup grupoGrado = new ButtonGroup();
    private JToggleButton[] botonesFiltro = new JToggleButton[7];
    private ButtonGroup grupoFiltro = new ButtonGroup();
    private String gradoFiltro = "";
    private JTable tabla;
    private DefaultTableModel modelo;
    private int idSeleccionado = 0;

    public pEstudiante() {
        setTitle("Gestion de Estudiantes - Nivel Secundaria");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 880, 610);
        contentPane = new JPanel(null);
        contentPane.setBackground(TemaUI.FONDO);
        setContentPane(contentPane);

        JButton btnAyuda = new JButton("? Ayuda");
        btnAyuda.addActionListener(e -> mostrarAyuda());
        contentPane.add(TemaUI.crearEncabezado(
                "GESTION DE ESTUDIANTES",
                "Registro y control de alumnos de 1ro a 6to de Secundaria",
                880, btnAyuda));

        JPanel panelForm = new JPanel(null);
        panelForm.setBackground(TemaUI.TARJETA);
        panelForm.setBorder(BorderFactory.createLineBorder(TemaUI.GRIS_CLARO, 1));
        panelForm.setBounds(20, 75, 825, 165);
        contentPane.add(panelForm);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(TemaUI.FUENTE_LABEL);
        lblNombre.setBounds(15, 15, 65, 22);
        panelForm.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setFont(TemaUI.FUENTE_TEXTO);
        txtNombre.setBounds(80, 14, 185, 26);
        panelForm.add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(TemaUI.FUENTE_LABEL);
        lblApellido.setBounds(285, 15, 65, 22);
        panelForm.add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setFont(TemaUI.FUENTE_TEXTO);
        txtApellido.setBounds(350, 14, 185, 26);
        panelForm.add(txtApellido);

        JLabel lblCi = new JLabel("CI:");
        lblCi.setFont(TemaUI.FUENTE_LABEL);
        lblCi.setBounds(555, 15, 30, 22);
        panelForm.add(lblCi);

        txtCi = new JTextField();
        txtCi.setFont(TemaUI.FUENTE_TEXTO);
        txtCi.setBounds(590, 14, 215, 26);
        panelForm.add(txtCi);

        JLabel lblGrado = new JLabel("Grado para Registrar / Editar:");
        lblGrado.setFont(TemaUI.FUENTE_LABEL);
        lblGrado.setForeground(TemaUI.PRIMARIO);
        lblGrado.setBounds(15, 50, 260, 20);
        panelForm.add(lblGrado);

        int xPos = 15;
        for (int i = 0; i < GRADOS.length; i++) {
            botonesGrado[i] = new JToggleButton(GRADOS[i]);
            botonesGrado[i].setBounds(xPos, 74, 126, 30);
            grupoGrado.add(botonesGrado[i]);
            if (i == 0) {
                botonesGrado[i].setSelected(true);
            }
            TemaUI.prepararToggleGrado(botonesGrado[i]);
            panelForm.add(botonesGrado[i]);
            xPos += 133;
        }

        JButton btnGuardar = new JButton("Guardar");
        TemaUI.estiloBoton(btnGuardar, TemaUI.EXITO);
        btnGuardar.setBounds(15, 120, 110, 30);
        btnGuardar.addActionListener(e -> guardarEstudiante());
        panelForm.add(btnGuardar);

        JButton btnActualizar = new JButton("Actualizar");
        TemaUI.estiloBoton(btnActualizar, TemaUI.SECUNDARIO);
        btnActualizar.setBounds(135, 120, 115, 30);
        btnActualizar.addActionListener(e -> actualizarEstudiante());
        panelForm.add(btnActualizar);

        JButton btnEliminar = new JButton("Eliminar");
        TemaUI.estiloBoton(btnEliminar, TemaUI.PELIGRO);
        btnEliminar.setBounds(260, 120, 110, 30);
        btnEliminar.addActionListener(e -> eliminarEstudiante());
        panelForm.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        TemaUI.estiloBoton(btnLimpiar, TemaUI.NEUTRO);
        btnLimpiar.setBounds(380, 120, 100, 30);
        btnLimpiar.addActionListener(e -> limpiarCampos());
        panelForm.add(btnLimpiar);

        JButton btnRespaldo = new JButton("Respaldo Binario (.dat)");
        TemaUI.estiloBoton(btnRespaldo, TemaUI.PRIMARIO);
        btnRespaldo.setBounds(615, 120, 190, 30);
        btnRespaldo.addActionListener(e -> respaldar());
        panelForm.add(btnRespaldo);

        JLabel lblFiltroCurso = new JLabel("Curso:");
        lblFiltroCurso.setFont(TemaUI.FUENTE_LABEL);
        lblFiltroCurso.setForeground(TemaUI.PRIMARIO);
        lblFiltroCurso.setBounds(20, 253, 50, 26);
        contentPane.add(lblFiltroCurso);

        int xFiltro = 75;
        for (int i = 0; i < ETIQUETAS_FILTRO.length; i++) {
            final int indice = i;
            botonesFiltro[i] = new JToggleButton(ETIQUETAS_FILTRO[i]);
            botonesFiltro[i].setBounds(xFiltro, 252, 104, 28);
            grupoFiltro.add(botonesFiltro[i]);
            if (i == 0) {
                botonesFiltro[i].setSelected(true);
            }
            TemaUI.prepararToggleGrado(botonesFiltro[i]);
            botonesFiltro[i].addActionListener(e -> {
                if (indice == 0) {
                    gradoFiltro = "";
                    txtBuscar.setText("");
                } else {
                    gradoFiltro = GRADOS[indice - 1];
                }
            });
            contentPane.add(botonesFiltro[i]);
            xFiltro += 111;
        }

        JLabel lblBuscar = new JLabel("Buscar (Nombre/CI):");
        lblBuscar.setFont(TemaUI.FUENTE_LABEL);
        lblBuscar.setBounds(20, 292, 130, 22);
        contentPane.add(lblBuscar);

        txtBuscar = new JTextField();
        txtBuscar.setFont(TemaUI.FUENTE_TEXTO);
        txtBuscar.setBounds(150, 290, 230, 26);
        contentPane.add(txtBuscar);

        JButton btnBuscar = new JButton("Buscar");
        TemaUI.estiloBoton(btnBuscar, TemaUI.SECUNDARIO);
        btnBuscar.setBounds(390, 290, 105, 26);
        btnBuscar.addActionListener(e -> cargarTabla(txtBuscar.getText().trim(), gradoFiltro));
        contentPane.add(btnBuscar);

        lblTotal = new JLabel("Total mostrados: 0");
        lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        lblTotal.setFont(TemaUI.FUENTE_LABEL);
        lblTotal.setForeground(TemaUI.PRIMARIO);
        lblTotal.setBounds(550, 292, 295, 22);
        contentPane.add(lblTotal);

        modelo = new DefaultTableModel(new Object[] { "ID", "Nombre", "Apellido", "CI", "Grado" }, 0) {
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
                    seleccionarBotonGrado(modelo.getValueAt(fila, 4).toString());
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 326, 825, 230);
        contentPane.add(scroll);

        cargarTabla("", "");
    }

    private String obtenerGradoSeleccionado() {
        for (int i = 0; i < botonesGrado.length; i++) {
            if (botonesGrado[i].isSelected()) {
                return GRADOS[i];
            }
        }
        return "";
    }

    private void seleccionarBotonGrado(String grado) {
        for (int i = 0; i < GRADOS.length; i++) {
            if (GRADOS[i].equalsIgnoreCase(grado)) {
                botonesGrado[i].setSelected(true);
                TemaUI.actualizarEstiloToggle(botonesGrado[i]);
                return;
            }
        }
    }

    private void cargarTabla(String texto, String grado) {
        modelo.setRowCount(0);
        Estudiante est = new Estudiante();
        ArrayList<Estudiante> lista = est.listarPorGradoYFiltro(texto, grado);
        for (Estudiante item : lista) {
            modelo.addRow(new Object[] {
                item.getIdEstudiante(),
                item.getNombre(),
                item.getApellido(),
                item.getCi(),
                item.getGrado()
            });
        }
        String etiqueta = grado.isEmpty() ? "Todos los cursos" : grado;
        lblTotal.setText(etiqueta + " - Mostrados: " + lista.size());
    }

    private void guardarEstudiante() {
        try {
            Estudiante est = new Estudiante();
            est.setNombre(txtNombre.getText().trim());
            est.setApellido(txtApellido.getText().trim());
            est.setCi(txtCi.getText().trim());
            est.setGrado(obtenerGradoSeleccionado());
            if (est.guardar()) {
                JOptionPane.showMessageDialog(this, "Estudiante registrado correctamente.");
                limpiarCampos();
                cargarTabla(txtBuscar.getText().trim(), gradoFiltro);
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
                    txtApellido.getText().trim(), txtCi.getText().trim(), obtenerGradoSeleccionado());
            if (est.actualizar()) {
                JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente.");
                limpiarCampos();
                cargarTabla(txtBuscar.getText().trim(), gradoFiltro);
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
        int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar al estudiante seleccionado?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Estudiante est = new Estudiante();
            if (est.eliminar(idSeleccionado)) {
                JOptionPane.showMessageDialog(this, "Estudiante eliminado.");
                limpiarCampos();
                cargarTabla(txtBuscar.getText().trim(), gradoFiltro);
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar estudiante.");
            }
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
        botonesGrado[0].setSelected(true);
    }

    private void mostrarAyuda() {
        String msg = "AYUDA - GESTION DE ESTUDIANTES:\n\n"
                + "- Para registrar: llene Nombre, Apellido, CI, elija el grado arriba y presione Guardar.\n"
                + "- Para filtrar por curso: haga clic en un boton de curso (ej. 5to Sec.) y presione Buscar.\n"
                + "- Tambien puede combinar curso + Nombre/CI y presionar Buscar.\n"
                + "- Para volver a ver los 240 estudiantes: seleccione Todos y presione Buscar.\n"
                + "- Respaldo Binario: guarda una copia de seguridad en respaldo_estudiantes.dat.";
        JOptionPane.showMessageDialog(this, msg, "Ayuda - Estudiantes", JOptionPane.INFORMATION_MESSAGE);
    }
}