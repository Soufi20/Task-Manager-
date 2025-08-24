import javax.swing.JButton;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
/*
SOUFI Oussama
CHOUGUI Kheir eddine
*/
public class RoundJButton extends JButton {

    public RoundJButton(String text) {
        super(text);
        setOpaque(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setForeground(Color.WHITE);
        setBackground(new Color(102, 204, 255));
        setPreferredSize(new Dimension(100, 40));
    }

    @Override
protected void paintComponent(Graphics g) {
    if (getModel().isArmed()) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(getBackground().darker());
        g2.fillRect(0, 0, getWidth(), getHeight());
    }

    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

    int arc = 20; // Adjust the arc value for rounding corners
    g2.setColor(getBackground());
    g2.fillRoundRect(0, 0, getWidth(), getHeight(), arc, arc);

    g2.setColor(getForeground());
    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, arc, arc);

    // Explicitly set the text position
    g2.setColor(getForeground());
    g2.drawString(getText(), (getWidth() - g2.getFontMetrics().stringWidth(getText())) / 2, getHeight() / 2 + g2.getFontMetrics().getAscent() / 2);

    g2.dispose();
}

   
}
