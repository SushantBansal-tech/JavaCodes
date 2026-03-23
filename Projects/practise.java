//package Projects;

 import java.awt.*;
import java.awt.event.*;
class EventTest extends Frame implements
ActionListener {
 TextField textField;
 EventTest()
 {
 // Component Creation
 textField = new TextField();
 textField.setBounds(60, 50, 180, 25);
 Button button = new Button("click Here");
 button.setBounds(100, 120, 80, 30);
 // Registering component with listener
 button.addActionListener(this);
 // add Components
 add(textField);
 add(button);
 setVisible(true);
 }

 // implementing method of actionListener
 public void actionPerformed(ActionEvent e)
 {
 // Setting text to field
 textField.setText("Event Test Successful!");
 }

 public static void main(String[] args)
 {
 new EventTest();
 }  }
    

