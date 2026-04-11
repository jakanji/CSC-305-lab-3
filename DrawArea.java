import javax.swing.*;
import java.awt.*;

/**
 * Represents the drawing area shown in the center of the frame window
 */
public class DrawArea extends JPanel {
    public DrawArea() {
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawString("Complexity", 80, 155);
        g.drawString("Size", 172, 275);
        g.drawString("Overall", 490, 275);

        g.setColor(Color.PINK);
        g.fillRect(80, 170, 90, 225);
        g.fillRect(172, 285, 90, 110);

        g.setColor(Color.GREEN);
        g.fillOval(470, 275, 120, 120);

        g.setColor(Color.BLACK);
        g.fillOval(495, 300, 18, 18);
        g.fillOval(545, 300, 18, 18);
        g.drawLine(495, 360, 575, 360);
    }
}
