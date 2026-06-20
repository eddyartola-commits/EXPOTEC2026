
package Degradados;

import java.awt.*;
import javax.swing.*;

public class GradientLabel extends JLabel {

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g;

        GradientPaint gp = new GradientPaint(
                0, 0, new Color(255, 80, 0),
                getWidth(), 0, new Color(255, 180, 0));

        g2.setPaint(gp);
        g2.setFont(getFont());

        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(getText(), 0, fm.getAscent());
    }
}