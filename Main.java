import javax.swing.*;
import java.awt.*;

/**
 * Main class for the application. Creates and displays the main application window
 * @author Jacob Akanji, Shuhaib Walahi
 */
public class Main extends JFrame {
    /**
     * Creates the menu bar and adds File, Action, and Help menus
     * @return the menuBar
     */
    private JMenuBar createMenu(){
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Color.CYAN);
        JMenu menu1 = new JMenu("File");
        JMenu menu2 = new JMenu("Action");
        JMenu menu3 = new JMenu("Help");
        JMenuItem menuItem = new JMenuItem();
        setJMenuBar(menuBar);
        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.add(menu3);
        menu1.add(menuItem);
        menu2.add(menuItem);
        menu3.add(menuItem);
        return menuBar;
    }

    public Main(){
        JMenuBar menuBar = createMenu();
        ToolBar toolBar = new ToolBar();
        StatusBar statusBar = new StatusBar();
        DrawArea drawArea = new DrawArea();
        BorderLayout border = new BorderLayout();
        this.setLayout(border);
        this.add(statusBar, BorderLayout.SOUTH);
        this.add(toolBar, BorderLayout.WEST);
        this.add(drawArea, BorderLayout.CENTER);
        this.add(menuBar, BorderLayout.NORTH);
    }

    public void main() {
        Main main = new Main();
        main.setTitle("Window Title");
        main.setSize(800, 600);
        main.setVisible(true);
    }
}
