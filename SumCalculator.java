import javax.swing.*;
import java.awt.event.*;

public class SumCalculator {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Sum Calculator");
        frame.setSize(300, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create first text field
        JTextField tf1 = new JTextField();
        tf1.setBounds(50, 50, 150, 30);
        frame.add(tf1);

        // Create second text field
        JTextField tf2 = new JTextField();
        tf2.setBounds(50, 90, 150, 30);
        frame.add(tf2);

        // Create button
        JButton btn = new JButton("Add");
        btn.setBounds(50, 130, 150, 30);
        frame.add(btn);

        // Create label for result
        JLabel resultLabel = new JLabel("Result: ");
        resultLabel.setBounds(50, 170, 150, 30);
        frame.add(resultLabel);

        // Add button click event
        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(tf1.getText());
                    int num2 = Integer.parseInt(tf2.getText());
                    int sum = num1 + num2;
                    resultLabel.setText("h: " + sum);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Enter valid numbers!");
                }
            }
        });

        // Make frame visible
        frame.setVisible(true);
    }
}
