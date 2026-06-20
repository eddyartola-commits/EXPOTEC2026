
package Degradados;

import java.awt.Color;
import java.awt.LinearGradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.Font;

public class BotonDegradado extends JButton {

    private Font fuentePersonalizada;

    public BotonDegradado() {
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setBorder(new EmptyBorder(10, 25, 10, 25));
        setForeground(Color.WHITE);
       
        // Asignamos una fuente inicial por defecto
        this.fuentePersonalizada = new Font("Arial", Font.BOLD, 14);
        super.setFont(this.fuentePersonalizada);
    }

    // Al sobreescribir el Setter, NetBeans se ve obligado a poner la propiedad "font" a la vista
    @Override
    public void setFont(Font font) {
        this.fuentePersonalizada = font;
        super.setFont(font);
        repaint(); // Redibuja el botón inmediatamente si cambias la fuente
    }

    @Override
    public Font getFont() {
        return this.fuentePersonalizada != null ? this.fuentePersonalizada : super.getFont();
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Asegura que el motor gráfico use la fuente seleccionada antes de pintar
        g.setFont(getFont());

        Graphics2D g2 = (Graphics2D) g.create();
       
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

        Point2D inicio = new Point2D.Float(0, getHeight());
        Point2D fin = new Point2D.Float(getWidth() * 0.8f, 0);
        float[] distribucion = {0.0f, 1.0f};

        Color colorInicio = new Color(43, 11, 84);  
        Color colorFin = new Color(255, 39, 59);    

        LinearGradientPaint lgp = new LinearGradientPaint(inicio, fin, distribucion, new Color[]{colorInicio, colorFin});
        g2.setPaint(lgp);

        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

        g2.dispose();
        super.paintComponent(g);
    }
}