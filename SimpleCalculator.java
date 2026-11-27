import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class SimpleCalculator {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SimpleCalculator::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Simple Calculator");

        JLabel firstLabel = new JLabel("First number:");
        JTextField firstField = new JTextField(12);
        JLabel secondLabel = new JLabel("Second number:");
        JTextField secondField = new JTextField(12);

        JPanel northPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        northPanel.add(firstLabel);
        northPanel.add(firstField);
        northPanel.add(secondLabel);
        northPanel.add(secondField);

        JButton addButton = new JButton("+");
        JButton subtractButton = new JButton("-");
        JButton multiplyButton = new JButton("*");
        JButton divideButton = new JButton("/");

        JPanel centerPanel = new JPanel(new GridLayout(1, 4, 5, 5));
        centerPanel.add(addButton);
        centerPanel.add(subtractButton);
        centerPanel.add(multiplyButton);
        centerPanel.add(divideButton);

        JLabel resultLabel = new JLabel("Result: ");
        JButton clearButton = new JButton("Clear");
        JPanel southPanel = new JPanel(new FlowLayout());
        southPanel.add(resultLabel);
        southPanel.add(clearButton);

        frame.setLayout(new BorderLayout());
        frame.add(northPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(southPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> calculate(firstField, secondField, resultLabel, "+"));
        subtractButton.addActionListener(e -> calculate(firstField, secondField, resultLabel, "-"));
        multiplyButton.addActionListener(e -> calculate(firstField, secondField, resultLabel, "*"));
        divideButton.addActionListener(e -> calculate(firstField, secondField, resultLabel, "/"));

        clearButton.addActionListener(e -> {
            firstField.setText("");
            secondField.setText("");
            resultLabel.setText("Result: ");
        });

        frame.setSize(450, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void calculate(JTextField firstField, JTextField secondField,
                          JLabel resultLabel, String operation) {
        try {
            double num1 = Double.parseDouble(firstField.getText().trim());
            double num2 = Double.parseDouble(secondField.getText().trim());
            double result;

            switch (operation) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        resultLabel.setText("Cannot divide by zero!");
                        return;
                    }
                    result = num1 / num2;
                    break;
                default:
                    resultLabel.setText("Unknown operation!");
                    return;
            }

            resultLabel.setText("Result: " + String.format(Locale.US, "%.2f", result));
        } catch (NumberFormatException ex) {
            resultLabel.setText("Please enter valid numbers!");
        }
    }
}