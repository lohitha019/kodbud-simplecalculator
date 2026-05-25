import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class CalculatorFrame extends JFrame implements ActionListener {

    JTextField num1Field, num2Field, resultField;
    JButton addButton, subButton, mulButton, divButton;

    CalculatorFrame() {

        setTitle("Simple Calculator");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label1 = new JLabel("First Number:");
        label1.setBounds(30, 30, 100, 30);
        add(label1);

        num1Field = new JTextField();
        num1Field.setBounds(150, 30, 150, 30);
        add(num1Field);

        JLabel label2 = new JLabel("Second Number:");
        label2.setBounds(30, 80, 100, 30);
        add(label2);

        num2Field = new JTextField();
        num2Field.setBounds(150, 80, 150, 30);
        add(num2Field);

        addButton = new JButton("+");
        addButton.setBounds(30, 140, 60, 40);
        addButton.addActionListener(this);
        add(addButton);

        subButton = new JButton("-");
        subButton.setBounds(100, 140, 60, 40);
        subButton.addActionListener(this);
        add(subButton);

        mulButton = new JButton("*");
        mulButton.setBounds(170, 140, 60, 40);
        mulButton.addActionListener(this);
        add(mulButton);

        divButton = new JButton("/");
        divButton.setBounds(240, 140, 60, 40);
        divButton.addActionListener(this);
        add(divButton);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(30, 200, 100, 30);
        add(resultLabel);

        resultField = new JTextField();
        resultField.setBounds(150, 200, 150, 30);
        resultField.setEditable(false);
        add(resultField);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        double num1 = Double.parseDouble(num1Field.getText());
        double num2 = Double.parseDouble(num2Field.getText());
        double result = 0;

        if (e.getSource() == addButton) {
            result = num1 + num2;
        }
        else if (e.getSource() == subButton) {
            result = num1 - num2;
        }
        else if (e.getSource() == mulButton) {
            result = num1 * num2;
        }
        else if (e.getSource() == divButton) {
            if (num2 != 0) {
                result = num1 / num2;
            }
            else {
                JOptionPane.showMessageDialog(this, "Cannot divide by zero");
                return;
            }
        }

        resultField.setText(String.valueOf(result));
    }

    public static void main(String[] args) {
        new CalculatorFrame();
    }
}
