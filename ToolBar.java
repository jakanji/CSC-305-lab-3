import javax.swing.*;
import java.awt.*;
/**
 * Represents the tool bar shown on the left side of the frame window
 */
public class ToolBar extends JPanel {
    public ToolBar(){
        this.setBackground(Color.YELLOW);
        GridLayout gridLayout = new GridLayout(6, 1);
        this.setLayout(gridLayout);
        JButton button1 = new JButton("File One");
        JButton button2 = new JButton("File Two");
        JButton button3 = new JButton("Another File");
        JButton button4 = new JButton("This Final File");
        JButton button5 = new JButton("File Ten");
        JButton button6 = new JButton("File Eleven");
        this.add(button1);
        this.add(button2);
        this.add(button3);
        this.add(button4);
        this.add(button5);
        this.add(button6);
    }
}
