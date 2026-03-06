package Views;

import javax.swing.*;
import java.awt.*;

public class PouView extends JPanel {
    private Color bodyColor;
    private boolean isSmiling = false;

    public PouView() {
        setPreferredSize(new Dimension(200, 300)); // Suggest a preferred size
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Calculate center coordinates
        int width = getWidth();
        int height = getHeight();
        int centerX = width / 2;
        int centerY = height / 2;

        // Set background color
        g.setColor(new Color(173, 216, 230)); // Light blue
        g.fillRect(0, 0, width, height);

        // Draw Pou's body (centered)
        int bodyWidth = 100;
        int bodyHeight = 150;
        g.setColor(bodyColor);
        g.fillOval(centerX - bodyWidth / 2, centerY - bodyHeight / 2, bodyWidth, bodyHeight);

        // Draw Pou's eyes
        g.setColor(Color.WHITE);
        g.fillOval(centerX - 25, centerY - 40, 20, 20); // Left eye
        g.fillOval(centerX + 5, centerY - 40, 20, 20);  // Right eye

        // Draw Pou's pupils
        g.setColor(Color.BLACK);
        g.fillOval(centerX - 17, centerY - 32, 10, 10); // Left pupil
        g.fillOval(centerX + 13, centerY - 32, 10, 10); // Right pupil

        // Draw Pou's mouth
        g.setColor(Color.PINK);
        if (isSmiling) {
            g.fillArc(centerX - 25, centerY + 10, 50, 30, 0, -180); // Smile
        } else {
            g.fillRect(centerX - 25, centerY + 20, 50, 5); // Neutral mouth
        }
    }

    public void setIsSmiling(boolean isSmiling) {
        this.isSmiling = isSmiling;
        repaint();
    }

    public void setBodyColor(Color bodyColor) {
        this.bodyColor = bodyColor;
        repaint();
    }
}
