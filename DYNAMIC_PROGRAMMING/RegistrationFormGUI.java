import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationFormGUI extends JFrame {
    private JLabel nameLabel, regNoLabel, jobLabel, addressLabel, emailLabel, mobileLabel, genderLabel, qualificationLabel;
    private JTextField nameField, regNoField, jobField, addressField, emailField, mobileField;
    private JRadioButton maleRadioButton, femaleRadioButton;
    private ButtonGroup genderButtonGroup;
    private JComboBox<String> qualificationComboBox;
    private JButton submitButton, clearButton;

    public RegistrationFormGUI() {
        setTitle("Registration Form");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(9, 2));

        nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        regNoLabel = new JLabel("Registration Number:");
        regNoField = new JTextField();

        jobLabel = new JLabel("Job:");
        jobField = new JTextField();

        addressLabel = new JLabel("Address:");
        addressField = new JTextField();

        emailLabel = new JLabel("Email ID:");
        emailField = new JTextField();

        mobileLabel = new JLabel("Mobile Number:");
        mobileField = new JTextField();

        genderLabel = new JLabel("Gender:");
        maleRadioButton = new JRadioButton("Male");
        femaleRadioButton = new JRadioButton("Female");
        genderButtonGroup = new ButtonGroup();
        genderButtonGroup.add(maleRadioButton);
        genderButtonGroup.add(femaleRadioButton);

        qualificationLabel = new JLabel("Qualification:");
        String[] qualifications = {"High School", "Associate's Degree", "Bachelor's Degree", "Master's Degree", "PhD"};
        qualificationComboBox = new JComboBox<>(qualifications);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Add action to submit button here
            }
        });

        clearButton = new JButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

       
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(maleRadioButton);
        genderPanel.add(femaleRadioButton);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(submitButton);
        buttonPanel.add(clearButton);
        add(nameField);
        add(nameLabel);
        // add(nameField);
        add(regNoField);
        add(regNoLabel);
        add(jobField);
        add(jobLabel);
        add(addressField);
        add(addressLabel);
        add(emailField);
        add(emailLabel);
        add(mobileField);
        add(mobileLabel);
        add(genderPanel); 
        add(genderLabel);
        add(qualificationComboBox);
        add(qualificationLabel);
        
        add(buttonPanel); // Add the panel containing submit and clear buttons

        setVisible(true);
    }

    private void clearFields() {
        nameField.setText("");
        regNoField.setText("");
        jobField.setText("");
        addressField.setText("");
        emailField.setText("");
        mobileField.setText("");
        genderButtonGroup.clearSelection();
        qualificationComboBox.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistrationFormGUI::new);
}
}