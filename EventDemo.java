import java.awt.*;
import java.awt.event.*;

public class EventDemo extends Frame implements ActionListener {

    Button b;
    Label l;

    EventDemo() {
        // Create button
        b = new Button("Click Me");
        b.setBounds(100, 100, 100, 30);

        // Create label
        l = new Label("Button not clicked");
        l.setBounds(80, 130, 150, 30);

        // Register event listener
        b.addActionListener(this);

        // Add components
        add(b);
        add(l);

        // Frame properties
        setSize(300, 250);
        setLayout(null);
        setVisible(true);

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    // Event handling method
    public void actionPerformed(ActionEvent e) {
        l.setText("Button Clicked!");
    }

    public static void main(String[] args) {
        new EventDemo();
    }
}