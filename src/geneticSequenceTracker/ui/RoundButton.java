package geneticSequenceTracker.ui;
import javax.swing.*;
import java.awt.*;

public class RoundButton extends JButton {
    private int diameter = 18; // default size

    public RoundButton() {
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
    }

    public RoundButton(int diameter) {
        this();
        this.diameter = diameter;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(diameter, diameter);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Fill circle with background color
        g2.setColor(getBackground());
        g2.fillOval(0, 0, diameter, diameter);

        g2.dispose();
    }

    @Override
    public boolean contains(int x, int y) {
        double dx = x - diameter / 2.0;
        double dy = y - diameter / 2.0;
        return dx * dx + dy * dy <= (diameter / 2.0) * (diameter / 2.0);
    }
}
