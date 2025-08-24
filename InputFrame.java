import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/*
SOUFI Oussama
CHOUGUI Kheir eddine
*/
public class InputFrame extends JFrame {
    private JTextField textField1;
    private JDateChooser jDateChooser1; 
    private JTextField textField3;
    private Taskm taskmReference;

    public InputFrame() {
        setTitle("Task Input");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        add(panel);
        placeComponents(panel);
         setLocation(new java.awt.Point(300, 160));
        setVisible(true);
    }

    public void setTaskmReference(Taskm taskmReference) {
        this.taskmReference = taskmReference;
    }

    private void placeComponents(JPanel panel) {
        panel.setLayout(new GridLayout(4, 2));

        JLabel label1 = new JLabel("NAME:");
        textField1 = new  RoundJTextField(21);
        JLabel label2 = new JLabel("DATE:");
        jDateChooser1 = new JDateChooser();
        JLabel label3 = new JLabel("DESCRIPTION:");
        textField3 = new RoundJTextField(10);

        JButton submitButton =new RoundJButton("SUBMIT");
        submitButton.setBackground(Color.pink);

        panel.add(label1);
        panel.add(textField1);
        panel.add(label2);
        panel.add(jDateChooser1);
        panel.add(label3);
        panel.add(textField3);
        panel.add(submitButton);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String column1 = textField1.getText();
                String column2 = jDateChooser1.getDate().toString(); 
                String column3 = textField3.getText();
                System.out.println(column2);

                if (column1.isEmpty() || column2.isEmpty() || column3.isEmpty()) {
                    JOptionPane.showMessageDialog(InputFrame.this, "Error: Please fill in all fields");
                } else {
                    taskmReference.addRowToTable(column1, column2, column3);
                }

              

               
                dispose();
            }
        });
    }
}
