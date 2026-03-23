import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MyFrame extends JFrame implements ActionListener {

    // Components of the Form
    private Container c;
    private JLabel title;
    private JLabel name;
    private JTextField tname;
    private JLabel regNo;
    private JTextField tRegNo;
    private JLabel dob;
    private JTextField tdob;
    private JLabel add;
    private JTextArea tadd;
    private JLabel email;
    private JTextField temail;
    private JLabel mno;
    private JTextField tmno;
    private JLabel gender;
    private JRadioButton male;
    private JRadioButton female;
    private ButtonGroup gengp;
    private JCheckBox[] qualifications;
    private JButton sub;
    private JButton clear;

    // constructor, to initialize the components
    // with default values.
    public MyFrame() {
        setTitle("Registration Form");
        setBounds(300, 90, 900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        c = getContentPane();
        c.setLayout(null);

        title = new JLabel("Registration Form");
        title.setFont(new Font("Arial", Font.PLAIN, 30));
        title.setSize(300, 30);
        title.setLocation(300, 30);
        c.add(title);

        name = new JLabel("Name");
        name.setFont(new Font("Arial", Font.PLAIN, 20));
        name.setSize(100, 20);
        name.setLocation(100, 100);
        c.add(name);

        tname = new JTextField();
        tname.setFont(new Font("Arial", Font.PLAIN, 15));
        tname.setSize(190, 20);
        tname.setLocation(200, 100);
        c.add(tname);

        regNo = new JLabel("Reg. No.");
        regNo.setFont(new Font("Arial", Font.PLAIN, 20));
        regNo.setSize(100, 20);
        regNo.setLocation(100, 150);
        c.add(regNo);

        tRegNo = new JTextField();
        tRegNo.setFont(new Font("Arial", Font.PLAIN, 15));
        tRegNo.setSize(150, 20);
        tRegNo.setLocation(200, 150);
        c.add(tRegNo);

        dob = new JLabel("DOB (dd/mm/yyyy)");
        dob.setFont(new Font("Arial", Font.PLAIN, 20));
        dob.setSize(200, 20);
        dob.setLocation(100, 200);
        c.add(dob);

        tdob = new JTextField();
        tdob.setFont(new Font("Arial", Font.PLAIN, 15));
        tdob.setSize(150, 20);
        tdob.setLocation(300, 200);
        c.add(tdob);

        add = new JLabel("Address");
        add.setFont(new Font("Arial", Font.PLAIN, 20));
        add.setSize(100, 20);
        add.setLocation(100, 250);
        c.add(add);

        tadd = new JTextArea();
        tadd.setFont(new Font("Arial", Font.PLAIN, 15));
        tadd.setSize(200, 75);
        tadd.setLocation(200, 250);
        tadd.setLineWrap(true);
        c.add(tadd);

        email = new JLabel("Email ID");
        email.setFont(new Font("Arial", Font.PLAIN, 20));
        email.setSize(100, 20);
        email.setLocation(100, 350);
        c.add(email);

        temail = new JTextField();
        temail.setFont(new Font("Arial", Font.PLAIN, 15));
        temail.setSize(150, 20);
        temail.setLocation(200, 350);
        c.add(temail);

        mno = new JLabel("Mobile");
        mno.setFont(new Font("Arial", Font.PLAIN, 20));
        mno.setSize(100, 20);
        mno.setLocation(100, 400);
        c.add(mno);

        tmno = new JTextField();
        tmno.setFont(new Font("Arial", Font.PLAIN, 15));
        tmno.setSize(150, 20);
        tmno.setLocation(200, 400);
        c.add(tmno);

        gender = new JLabel("Gender");
        gender.setFont(new Font("Arial", Font.PLAIN, 20));
        gender.setSize(100, 20);
        gender.setLocation(100, 450);
        c.add(gender);

        male = new JRadioButton("Male");
        male.setFont(new Font("Arial", Font.PLAIN, 15));
        male.setSelected(true);
        male.setSize(75, 20);
        male.setLocation(200, 450);
        c.add(male);

        female = new JRadioButton("Female");
        female.setFont(new Font("Arial", Font.PLAIN, 15));
        female.setSelected(false);
        female.setSize(80, 20);
        female.setLocation(275, 450);
        c.add(female);

        gengp = new ButtonGroup();
        gengp.add(male);
        gengp.add(female);

        qualifications = new JCheckBox[5];
        qualifications[0] = new JCheckBox("10th");
        qualifications[1] = new JCheckBox("12th");
        qualifications[2] = new JCheckBox("B.Tech");
        qualifications[3] = new JCheckBox("M.Tech");
        qualifications[4] = new JCheckBox("Ph.D");
        for (int i = 0; i < 5; i++) {
            qualifications[i].setFont(new Font("Arial", Font.PLAIN, 15));
            qualifications[i].setSize(100, 20);
            qualifications[i].setLocation(100 + i * 100, 500);
            c.add(qualifications[i]);
        }

        sub = new JButton("Submit");
        sub.setFont(new Font("Arial", Font.PLAIN, 15));
        sub.setSize(100, 20);
        sub.setLocation(150, 550);
        sub.addActionListener(this);
        c.add(sub);

        clear = new JButton("Clear");
        clear.setFont(new Font("Arial", Font.PLAIN, 15));
        clear.setSize(100, 20);
        clear.setLocation(270, 550);
        clear.addActionListener(this);
        c.add(clear);

        setVisible(true);
    }

    // method actionPerformed()
    // to get the action performed
    // by the user and act accordingly
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sub) {
            String data = "Name: " + tname.getText() + "\n"
                    + "Reg. No.: " + tRegNo.getText() + "\n"
                    + "DOB: " + tdob.getText() + "\n"
                    + "Address: " + tadd.getText() + "\n"
                    + "Email ID: " + temail.getText() + "\n"
                    + "Mobile: " + tmno.getText() + "\n"
                    + "Gender: " + (male.isSelected() ? "Male" : "Female") + "\n"
                    + "Qualifications: ";
            for (int i = 0; i < 5; i++) {
                if (qualifications[i].isSelected()) {
                    data += qualifications[i].getText() + " ";
                }
            }

            JOptionPane.showMessageDialog(this, data, "Registration Details", JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == clear) {
            tname.setText("");
            tRegNo.setText("");
            tdob.setText("");
            tadd.setText("");
            temail.setText("");
            tmno.setText("");
            male.setSelected(true);
            for (int i = 0; i < 5; i++) {
                qualifications[i].setSelected(false);
            }
        }
    }
}

// Driver Code
class javaregistrationform {

    public static void main(String[] args) throws Exception {
        MyFrame f = new MyFrame();
    }
}
