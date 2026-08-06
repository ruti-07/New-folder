import javax.swing.*;
import java.awt.event.*;

public class AddNumbers implements ActionListener {

    JFrame f;
    JTextField t1, t2, t3;
    JButton b;

    AddNumbers() {
        f = new JFrame("Addition");

        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        b = new JButton("Add");

        t1.setBounds(50, 40, 150, 30);
        t2.setBounds(50, 80, 150, 30);
        b.setBounds(50, 120, 80, 30);
        t3.setBounds(50, 160, 150, 30);

        b.addActionListener(this);

        f.add(t1);
        f.add(t2);
        f.add(b);
        f.add(t3);

        f.setSize(300, 300);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        int a = Integer.parseInt(t1.getText());
        int b = Integer.parseInt(t2.getText());
        int sum = a + b;
        t3.setText("Sum = " + sum);
    }

    public static void main(String[] args) {
        new AddNumbers();
    }
}