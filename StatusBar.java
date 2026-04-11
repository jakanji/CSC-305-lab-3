import javax.swing.*;
import java.awt.*;
/**
 * Represents the status bar shown at the bottom of the frame window
 */
public class StatusBar extends JPanel {
    public StatusBar(){
        this.setBackground(new Color(128, 0, 128));
        JLabel status = new JLabel("status");
        this.add(status);
    }
}