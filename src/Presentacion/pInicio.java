package Presentacion;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.ImageIcon;

public class pInicio extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JLabel lblReloj;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    pInicio frame = new pInicio();
                    frame.setLocationRelativeTo(null);
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public pInicio() {
        setTitle("Sistema de Gestion Academica - Nivel Secundaria");
        setResizable(false);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 580, 480);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                confirmarSalida();
            }
        });

        crearMenuBar();

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(TemaUI.FONDO);
        setContentPane(contentPane);

        JPanel panelCentro = new JPanel(null);
        panelCentro.setBackground(TemaUI.FONDO);
        contentPane.add(panelCentro, BorderLayout.CENTER);

        JButton btnAyudaTop = new JButton("? Ayuda");
        btnAyudaTop.addActionListener(e -> mostrarAyuda());
        panelCentro.add(TemaUI.crearEncabezado(
                "SISTEMA DE GESTION ACADEMICA",
                "Nivel Secundaria (1ro a 6to) - Control Escolar Integral",
                580, btnAyudaTop));

        JPanel tarjeta = new JPanel(null);
        tarjeta.setBackground(TemaUI.TARJETA);
        tarjeta.setBorder(BorderFactory.createLineBorder(TemaUI.GRIS_CLARO, 1));
        tarjeta.setBounds(35, 85, 495, 295);
        panelCentro.add(tarjeta);

        JLabel lblMenu = new JLabel("SELECCIONE UN MODULO");
        lblMenu.setHorizontalAlignment(SwingConstants.CENTER);
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblMenu.setForeground(TemaUI.PRIMARIO);
        lblMenu.setBounds(20, 18, 455, 24);
        tarjeta.add(lblMenu);

        JButton btnEstudiantes = new JButton("Gestion de Estudiantes");
        btnEstudiantes.setIcon(new ImageIcon("C:\\Users\\HP VICTUS\\Downloads\\png\\001-estudiantes.png"));
        TemaUI.estiloBoton(btnEstudiantes, TemaUI.SECUNDARIO);
        btnEstudiantes.setBounds(35, 60, 200, 48);
        btnEstudiantes.addActionListener(e -> abrirEstudiantes());
        tarjeta.add(btnEstudiantes);

        JButton btnDocentes = new JButton("Gestion de Docentes");
        btnDocentes.setIcon(new ImageIcon("C:\\Users\\HP VICTUS\\Downloads\\png\\004-profesor.png"));
        TemaUI.estiloBoton(btnDocentes, TemaUI.SECUNDARIO);
        btnDocentes.setBounds(260, 60, 200, 48);
        btnDocentes.addActionListener(e -> abrirDocentes());
        tarjeta.add(btnDocentes);

        JButton btnMaterias = new JButton("Gestion de Materias");
        btnMaterias.setIcon(new ImageIcon("C:\\Users\\HP VICTUS\\Downloads\\png\\002-biblioteca.png"));
        TemaUI.estiloBoton(btnMaterias, TemaUI.SECUNDARIO);
        btnMaterias.setBounds(35, 125, 200, 48);
        btnMaterias.addActionListener(e -> abrirMaterias());
        tarjeta.add(btnMaterias);

        JButton btnCalificaciones = new JButton("Registro de Notas");
        btnCalificaciones.setIcon(new ImageIcon("C:\\Users\\HP VICTUS\\Downloads\\png\\003-boleta-de-calificaciones.png"));
        TemaUI.estiloBoton(btnCalificaciones, TemaUI.SECUNDARIO);
        btnCalificaciones.setBounds(260, 125, 200, 48);
        btnCalificaciones.addActionListener(e -> abrirCalificaciones());
        tarjeta.add(btnCalificaciones);

        JButton btnBoletin = new JButton("Generar Boletin por Periodo");
        TemaUI.estiloBoton(btnBoletin, TemaUI.EXITO);
        btnBoletin.setBounds(35, 190, 425, 42);
        btnBoletin.addActionListener(e -> abrirBoletin());
        tarjeta.add(btnBoletin);

        JButton btnAcerca = new JButton("Acerca de");
        TemaUI.estiloBoton(btnAcerca, TemaUI.NEUTRO);
        btnAcerca.setBounds(35, 245, 200, 32);
        btnAcerca.addActionListener(e -> mostrarAcercaDe());
        tarjeta.add(btnAcerca);

        JButton btnSalir = new JButton("Salir del Sistema");
        TemaUI.estiloBoton(btnSalir, TemaUI.PELIGRO);
        btnSalir.setBounds(260, 245, 200, 32);
        btnSalir.addActionListener(e -> confirmarSalida());
        tarjeta.add(btnSalir);

        JPanel barraEstado = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 6));
        barraEstado.setBackground(Color.WHITE);
        barraEstado.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, TemaUI.GRIS_CLARO));
        JLabel lblUsuario = new JLabel("Usuario: Administrador  |  BD: MySQL Activa  |");
        lblUsuario.setFont(TemaUI.FUENTE_SUBTITULO);
        lblUsuario.setForeground(TemaUI.TEXTO);
        lblReloj = new JLabel();
        lblReloj.setFont(TemaUI.FUENTE_LABEL);
        lblReloj.setForeground(TemaUI.PRIMARIO);
        barraEstado.add(lblUsuario);
        barraEstado.add(lblReloj);
        contentPane.add(barraEstado, BorderLayout.SOUTH);

        iniciarReloj();
    }

    private void crearMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> confirmarSalida());
        menuArchivo.add(itemSalir);

        JMenu menuModulos = new JMenu("Modulos");
        JMenuItem itemEst = new JMenuItem("Estudiantes (1ro a 6to Secundaria)");
        itemEst.addActionListener(e -> abrirEstudiantes());
        JMenuItem itemDoc = new JMenuItem("Docentes");
        itemDoc.addActionListener(e -> abrirDocentes());
        JMenuItem itemMat = new JMenuItem("Materias");
        itemMat.addActionListener(e -> abrirMaterias());
        JMenuItem itemCal = new JMenuItem("Calificaciones");
        itemCal.addActionListener(e -> abrirCalificaciones());
        JMenuItem itemBol = new JMenuItem("Boletin por Periodo");
        itemBol.addActionListener(e -> abrirBoletin());

        menuModulos.add(itemEst);
        menuModulos.add(itemDoc);
        menuModulos.add(itemMat);
        menuModulos.add(itemCal);
        menuModulos.addSeparator();
        menuModulos.add(itemBol);

        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemManual = new JMenuItem("Manual de Uso");
        itemManual.addActionListener(e -> mostrarAyuda());
        JMenuItem itemAcerca = new JMenuItem("Acerca de...");
        itemAcerca.addActionListener(e -> mostrarAcercaDe());

        menuAyuda.add(itemManual);
        menuAyuda.add(itemAcerca);

        menuBar.add(menuArchivo);
        menuBar.add(menuModulos);
        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);
    }

    private void iniciarReloj() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        lblReloj.setText(LocalDateTime.now().format(formato));
        Timer timer = new Timer(1000, e -> lblReloj.setText(LocalDateTime.now().format(formato)));
        timer.start();
    }

    private void abrirEstudiantes() {
        pEstudiante v = new pEstudiante();
        v.setLocationRelativeTo(null);
        v.setVisible(true);
    }

    private void abrirDocentes() {
        pDocente v = new pDocente();
        v.setLocationRelativeTo(null);
        v.setVisible(true);
    }

    private void abrirMaterias() {
        pMateria v = new pMateria();
        v.setLocationRelativeTo(null);
        v.setVisible(true);
    }

    private void abrirCalificaciones() {
        pCalificacion v = new pCalificacion();
        v.setLocationRelativeTo(null);
        v.setVisible(true);
    }

    private void abrirBoletin() {
        pBoletin v = new pBoletin();
        v.setLocationRelativeTo(null);
        v.setVisible(true);
    }

    private void mostrarAyuda() {
        String mensaje = "GUIA RAPIDA DEL SISTEMA DE GESTION ACADEMICA:\n\n"
                + "1. Estudiantes: Seleccione el curso mediante los botones de 1ro a 6to de Secundaria,\n"
                + "   filtre por grado o busque por nombre/CI y genere respaldos binarios (.dat).\n"
                + "2. Docentes: Registre y actualice profesores con sus especialidades.\n"
                + "3. Materias: Administre las 14 asignaturas de secundaria y sus docentes asignados.\n"
                + "4. Calificaciones: Ingrese notas del 0 al 100 por trimestre; el promedio es automatico.\n"
                + "5. Boletin: Consulte el rendimiento trimestral y exportelo a archivo de texto (.txt).";
        JOptionPane.showMessageDialog(this, mensaje, "Manual de Uso", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarAcercaDe() {
        String mensaje = "Sistema de Gestion Academica v2.0 - Nivel Secundaria\n"
                + "Arquitectura en 3 Capas (Datos, Logica, Presentacion)\n"
                + "Persistencia: MySQL, Archivos Binarios (.dat) y Texto (.txt)\n"
                + "Materia: Programacion II - Gestion 2026";
        JOptionPane.showMessageDialog(this, mensaje, "Acerca del Sistema", JOptionPane.INFORMATION_MESSAGE);
    }

    private void confirmarSalida() {
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Esta seguro de que desea salir del sistema?",
                "Confirmar Salida",
                JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}