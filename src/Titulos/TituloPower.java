package Titulos;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.TextLayout;
import javax.swing.JLabel;

public class TituloPower extends JLabel {

    public TituloPower() {
        // Configuramos una fuente por defecto robusta e inclinada (Bold + Italic)
        // 'Impact' o 'Arial' funcionan excelente para este estilo deportivo
        setFont(new Font("Impact", Font.BOLD | Font.ITALIC, 38));
        setHorizontalAlignment(JLabel.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
       
        // Máxima calidad de renderizado para las fuentes
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        Font font = getFont();
        g2.setFont(font);

        // --- LÍNEA 1: "POWER FIT" ---
        String txtPower = "POWER ";
        String txtFit = "FIT";
       
        // Calculamos posiciones para centrar la primera línea
        int anchoPower = g2.getFontMetrics().stringWidth(txtPower);
        int anchoFit = g2.getFontMetrics().stringWidth(txtFit);
        int totalLinea1 = anchoPower + anchoFit;
       
        int x1 = (getWidth() - totalLinea1) / 2;
        int y1 = font.getSize() + 10; // Margen superior

        // Dibujar "POWER " en color gris claro / blanco
        g2.setColor(new Color(220, 220, 224));
        g2.drawString(txtPower, x1, y1);

        // Dibujar "FIT" con degradado (Rojo a Naranja)
        Color rojoSaturado = new Color(255, 39, 59);
        Color naranjaBrillante = new Color(255, 130, 68);
       
        GradientPaint gradienteFit = new GradientPaint(
            x1 + anchoPower, 0, rojoSaturado,
            x1 + totalLinea1, 0, naranjaBrillante
        );
        g2.setPaint(gradienteFit);
        g2.drawString(txtFit, x1 + anchoPower, y1);

        // --- LÍNEA 2: "STRIKE" ---
        String txtStrike = "STRIKE";
        int anchoStrike = g2.getFontMetrics().stringWidth(txtStrike);
       
        int x2 = (getWidth() - anchoStrike) / 2;
        int y2 = y1 + font.getSize() + 5; // Salto de línea

        // Dibujar "STRIKE" con el degradado completo de izquierda a derecha
        GradientPaint gradienteStrike = new GradientPaint(
            x2, 0, rojoSaturado,
            x2 + anchoStrike, 0, naranjaBrillante
        );
        g2.setPaint(gradienteStrike);
        g2.drawString(txtStrike, x2, y2);

        g2.dispose();
    }
}
