package Presentacion;

import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class pInicio extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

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
        setTitle("Sistema de Gestion Academica - Colegio");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 480, 380);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("SISTEMA DE GESTION ACADEMICA");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitulo.setBounds(20, 20, 424, 30);
        contentPane.add(lblTitulo);

        JButton btnEstudiantes = new JButton("Gestion de Estudiantes");
        btnEstudiantes.setBounds(115, 75, 235, 35);
        btnEstudiantes.addActionListener(e -> {
            pEstudiante v = new pEstudiante();
            v.setLocationRelativeTo(null);
            v.setVisible(true);
        });
        contentPane.add(btnEstudiantes);

        JButton btnDocentes = new JButton("Gestion de Docentes");
        btnDocentes.setBounds(115, 125, 235, 35);
        btnDocentes.addActionListener(e -> {
            pDocente v = new pDocente();
            v.setLocationRelativeTo(null);
            v.setVisible(true);
        });
        contentPane.add(btnDocentes);

        JButton btnMaterias = new JButton("Gestion de Materias");
        btnMaterias.setBounds(115, 175, 235, 35);
        btnMaterias.addActionListener(e -> {
            pMateria v = new pMateria();
            v.setLocationRelativeTo(null);
            v.setVisible(true);
        });
        contentPane.add(btnMaterias);

        JButton btnCalificaciones = new JButton("Registro de Calificaciones");
        btnCalificaciones.setBounds(115, 225, 235, 35);
        btnCalificaciones.addActionListener(e -> {
            pCalificacion v = new pCalificacion();
            v.setLocationRelativeTo(null);
            v.setVisible(true);
        });
        contentPane.add(btnCalificaciones);

        JButton btnBoletin = new JButton("Generar Boletin por Periodo");
        btnBoletin.setBounds(115, 275, 235, 35);
        btnBoletin.addActionListener(e -> {
            pBoletin v = new pBoletin();
            v.setLocationRelativeTo(null);
            v.setVisible(true);
        });
        contentPane.add(btnBoletin);
    }
}