
package LAB4;
import java.awt.*;
import java.awt.event.*;
public class Invalid extends Frame implements ActionListener {
    private TextField num1Field, num2Field, resultField;
    private Button addButton, subtractButton, multiplyButton, divideButton;

    public Invalid() {
        num1Field = new TextField();
        num1Field.setBounds(100, 40, 80, 20);

        num2Field = new TextField();
        num2Field.setBounds(100, 80, 80, 20);

        resultField = new TextField();
        resultField.setBounds(100, 120, 80, 20);
        resultField.setEditable(false);

        addButton = new Button("+");
        addButton.setBounds(100, 160, 80, 30);
        addButton.addActionListener(this);

        subtractButton = new Button("-");
        subtractButton.setBounds(100, 200, 80, 30);
        subtractButton.addActionListener(this);

        multiplyButton = new Button("*");
        multiplyButton.setBounds(100, 240, 80, 30);
        multiplyButton.addActionListener(this);

        divideButton = new Button("/");
        divideButton.setBounds(100, 280, 80, 30);
        divideButton.addActionListener(this);

        add(num1Field);
        add(num2Field);
        add(resultField);
        add(addButton);
        add(subtractButton);
        add(multiplyButton);
        add(divideButton);

        setTitle("Calculator");
        setSize(300, 400);
        setLayout(null);
        setVisible(true);
        
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        String operator = e.getActionCommand();
    
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());
            
            // Check for invalid input (empty string)
            if (num1Field.getText().isEmpty() || num2Field.getText().isEmpty()) {
                throw new NumberFormatException();
            }
    
            if (operator.equals("+")) {
                double result = num1 + num2;
                resultField.setText(Double.toString(result));
            } else if (operator.equals("-")) {
                double result = num1 - num2;
                resultField.setText(Double.toString(result));
            } else if (operator.equals("*")) {
                double result = num1 * num2;
                resultField.setText(Double.toString(result));
            } else if (operator.equals("/")) {
                if (num2 == 0) {
                    resultField.setText("Division by zero is not allowed");
                } else {
                    double result = num1 / num2;
                    resultField.setText(Double.toString(result));
                }
            }
        } catch (NumberFormatException ex) {
            resultField.setText("Invalid input");
        }
    }

    public static void main(String args[]) {
        new Invalid();
    }
}