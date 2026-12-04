package Presentacion;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.plaf.basic.BasicToggleButtonUI;
import javax.swing.table.JTableHeader;

public class TemaUI {
    public static final Color PRIMARIO = new Color(26, 54, 93);
    public static final Color SECUNDARIO = new Color(43, 108, 176);
    public static final Color EXITO = new Color(47, 133, 90);
    public static final Color PELIGRO = new Color(197, 48, 48);
    public static final Color NEUTRO = new Color(100, 116, 139);
    public static final Color AYUDA = new Color(214, 158, 46);
    public static final Color FONDO = new Color(241, 245, 249);
    public static final Color TARJETA = Color.WHITE;
    public static final Color TEXTO = new Color(30, 41, 59);
    public static final Color GRIS_CLARO = new Color(226, 232, 240);

    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FUENTE_LABEL = new Font("Segoe UI", Font.BOLD, 12);
    public static final Font FUENTE_TEXTO = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FUENTE_BOTON = new Font("Segoe UI", Font.BOLD, 12);

    public static void estiloBoton(JButton btn, Color colorFondo) {
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFont(FUENTE_BOTON);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void estiloBotonClaro(JButton btn) {
        btn.setBackground(GRIS_CLARO);
        btn.setForeground(TEXTO);
        btn.setFont(FUENTE_BOTON);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void prepararToggleGrado(JToggleButton btn) {
        btn.setUI(new BasicToggleButtonUI());
        btn.setFont(FUENTE_BOTON);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        actualizarEstiloToggle(btn);
        btn.addItemListener(e -> actualizarEstiloToggle(btn));
    }

    public static void actualizarEstiloToggle(JToggleButton btn) {
        if (btn.isSelected()) {
            btn.setBackground(SECUNDARIO);
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createLineBorder(PRIMARIO, 2));
        } else {
            btn.setBackground(GRIS_CLARO);
            btn.setForeground(TEXTO);
            btn.setBorder(BorderFactory.createLineBorder(new Color(203, 213, 225), 1));
        }
    }

    public static void estiloTabla(JTable tabla) {
        tabla.setFont(FUENTE_TEXTO);
        tabla.setRowHeight(26);
        tabla.setSelectionBackground(new Color(190, 227, 248));
        tabla.setSelectionForeground(TEXTO);
        tabla.setGridColor(new Color(226, 232, 240));
        tabla.setShowVerticalLines(false);
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(PRIMARIO);
        header.setForeground(Color.WHITE);
        header.setFont(FUENTE_LABEL);
        header.setPreferredSize(new Dimension(header.getWidth(), 30));
    }

    public static JPanel crearEncabezado(String titulo, String subtitulo, int ancho, JButton btnAyuda) {
        JPanel header = new JPanel(null);
        header.setBackground(PRIMARIO);
        header.setBounds(0, 0, ancho, 62);

        JLabel lblTit = new JLabel(titulo);
        lblTit.setForeground(Color.WHITE);
        lblTit.setFont(FUENTE_TITULO);
        lblTit.setBounds(20, 8, ancho - 150, 26);
        header.add(lblTit);

        JLabel lblSub = new JLabel(subtitulo);
        lblSub.setForeground(new Color(203, 213, 225));
        lblSub.setFont(FUENTE_SUBTITULO);
        lblSub.setBounds(20, 34, ancho - 150, 18);
        header.add(lblSub);

        if (btnAyuda != null) {
            estiloBoton(btnAyuda, AYUDA);
            btnAyuda.setBounds(ancho - 125, 16, 95, 30);
            header.add(btnAyuda);
        }
        return header;
    }
}