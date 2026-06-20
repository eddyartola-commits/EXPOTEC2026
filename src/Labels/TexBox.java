
package Labels;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class TexBox extends JPanel {

    private JTextField txtInput;
    private JLabel lblIcono;
    private int radioEsquinas = 20;

    // 🔹 Texto placeholder
    private String placeholder = "PULSO CARDIACO";

    // Constructor
    public TexBox() {
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 10));

        // Bloque del icono
        lblIcono = new JLabel();
        lblIcono.setHorizontalAlignment(SwingConstants.CENTER);
        lblIcono.setPreferredSize(new Dimension(50, 50));

        // Caja de texto con placeholder dibujado
        txtInput = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // Dibujar placeholder si está vacío
                if (getText().isEmpty()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(200, 200, 200)); // color placeholder
                    g2.setFont(getFont());
                    g2.drawString(placeholder, 5, getHeight() / 2 + getFont().getSize() / 2 - 2);
                    g2.dispose();
                }
            }
        };
        txtInput.setFont(new Font("Questrial", Font.PLAIN, 16));
        txtInput.setForeground(Color.WHITE);
        txtInput.setBackground(new Color(25, 10, 40));
        txtInput.setBorder(null);
        txtInput.setCaretColor(Color.WHITE);
        txtInput.setEditable(true);

        // Agregar componentes
        add(lblIcono, BorderLayout.WEST);
        add(txtInput, BorderLayout.CENTER);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int ancho = getWidth();
        int alto = getHeight();
        int anchoIcono = lblIcono.getPreferredSize().width;

        // Fondo principal
        g2.setColor(new Color(25, 10, 40));
        g2.fill(new RoundRectangle2D.Double(0, 0, ancho, alto, radioEsquinas, radioEsquinas));

        // Bloque del icono
        g2.setColor(new Color(80, 30, 110));
        g2.setClip(new RoundRectangle2D.Double(0, 0, ancho, alto, radioEsquinas, radioEsquinas));
        g2.fillRect(0, 0, anchoIcono, alto);
        g2.setClip(null);

        // Borde
        g2.setColor(new Color(110, 60, 150));
        g2.setStroke(new BasicStroke(2));
        g2.draw(new RoundRectangle2D.Double(1, 1, ancho - 2, alto - 2, radioEsquinas, radioEsquinas));

        g2.dispose();
    }

    // Métodos públicos
    public String getText() {
        return txtInput.getText();
    }

    public void setText(String texto) {
        txtInput.setText(texto);
    }

    public void setIcon(Icon icono) {
        lblIcono.setIcon(icono);
    }

    // 🔹 Métodos para editar el placeholder
    public void setPlaceholderText(String placeholder) {
        this.placeholder = placeholder;
        repaint(); // fuerza redibujar
    }

    public String getPlaceholderText() {
        return placeholder;
    }
    
}