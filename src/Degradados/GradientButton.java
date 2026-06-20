
package Degradados;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import javax.swing.JButton;

public class GradientButton extends JButton {

    // Colores para las letras (Naranja a Amarillo)
    private final Color textoInicio = new Color(240, 40, 0);
    private final Color textoFin = new Color(252, 180, 20);

    // Colores para el FONDO del botón (Negro/Azul oscuro a Morado)
    private final Color fondoInicio = new Color(5, 6, 15);     // Casi negro (Izquierda)
    private final Color fondoFin = new Color(110, 30, 120);    // Morado/Púrpura (Derecha)

    public GradientButton(String texto) {
        super(texto);
        
        // Configuraciones obligatorias para que Swing no meta su propio diseño
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Fuente gruesa para que resalte
        setFont(new Font("Impact", Font.PLAIN, 24)); 
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g.create();
        
        // Activar suavizado de bordes (Antialiasing) para las curvas y las letras
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // --- 1. PINTAR EL FONDO CON DEGRADADO NEGRO A MORADO ---
        // Creamos el degradado horizontal para el fondo del botón
        GradientPaint gpFondo = new GradientPaint(
            0, 0, fondoInicio, 
            getWidth(), 0, fondoFin
        );
        g2d.setPaint(gpFondo);
        
        // Dibujamos el botón redondeado. 
        // El último parámetro (getHeight()) hace que las esquinas sean perfectamente circulares (forma de cápsula)
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());

        // --- 2. CALCULAR CENTRADO DEL TEXTO ---
        g2d.setFont(getFont());
        int anchoTexto = g2d.getFontMetrics().stringWidth(getText());
        int altoTexto = g2d.getFontMetrics().getAscent();
        
        int x = (getWidth() - anchoTexto) / 2;
        int y = (getHeight() + altoTexto) / 2 - 3; 

        // --- 3. PINTAR LAS LETRAS CON DEGRADADO NARANJA ---
        GradientPaint gpTexto = new GradientPaint(
            x, 0, textoInicio, 
            x + anchoTexto, 0, textoFin
        );
        g2d.setPaint(gpTexto);

        // Convertir texto a forma vectorial para saltarse restricciones del sistema operativo
        FontRenderContext frc = g2d.getFontRenderContext();
        GlyphVector gv = g2d.getFont().createGlyphVector(frc, getText());
        Shape textoComoForma = gv.getOutline(x, y);

        // Rellenar las letras
        g2d.fill(textoComoForma);
        
        g2d.dispose();
    }
}
