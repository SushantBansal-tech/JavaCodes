package LAB4;
import java.awt.*;  
import java.awt.event.*;  
class Add extends Frame implements ActionListener {  
    TextField num1Field, num2Field, resultField;  
    Button addButton; 
    Add() {  
        // create components
        num1Field = new TextField();  
        num1Field.setBounds(60, 50, 80, 20);  
        
        num2Field = new TextField();  
        num2Field.setBounds(180, 50, 80, 20);  
        
        addButton = new Button("Add");  
        addButton.setBounds(100, 80, 80, 30);  
        addButton.addActionListener(this); // register listener
        
        resultField = new TextField();  
        resultField.setBounds(100, 120, 80, 20);  
        resultField.setEditable(false); // make result field read-only
        
        // add components and set size, layout, and visibility
        add(addButton);  
        add(num1Field);  
        add(num2Field);  
        add(resultField);  
        
        setSize(300, 200);  
        setLayout(null);  
        setVisible(true);  
    }  
    
    public void actionPerformed(ActionEvent e) {  
        // perform addition when button is clicked
        try {
            int num1 = Integer.parseInt(num1Field.getText());
            int num2 = Integer.parseInt(num2Field.getText());
            int result = num1 + num2;
            resultField.setText(Integer.toString(result));
        } catch (NumberFormatException ex) {
            resultField.setText("Invalid input");
        }
    }  

    public static void main(String args[]) {  
        new Add();  
    }  
} 