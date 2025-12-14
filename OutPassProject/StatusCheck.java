import javax.swing.*;
import java.awt.*;
import java.io.*;
public class StatusCheck extends JFrame
 {
    JTextField rollField;
    public StatusCheck()
 {
        setTitle("Check OutPass Status");
        setSize(350, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        JLabel label = new JLabel("Enter Roll Number:");
        label.setBounds(30, 30, 150, 30);
        add(label);
        rollField = new JTextField();
        rollField.setBounds(160, 30, 130, 30);
        add(rollField);
        JButton btn = new JButton("Show OutPass");
        btn.setBounds(90, 90, 150, 40);
        add(btn);
        btn.addActionListener(e -> showOutPass());
    }
    void showOutPass()
 {
        String roll = rollField.getText();
        boolean found = false;
        try {
            BufferedReader br = new BufferedReader(new FileReader("requests.txt"));
            String line;
            while ((line = br.readLine()) != null) 
               {
                String[] parts = line.split(",");
                if (parts.length == 6 && parts[1].equals(roll)) 
                  {
                  found = true;
                    new OutPassCard(
                            parts[0],  // name
                            parts[1],  // roll
                            parts[2],  // reason
                            parts[3],  // out time
                            parts[4],  // in time
                            parts[5]   // status
                    ).setVisible(true);
                    break;
                }
            }
            br.close();

            if (!found) {
                JOptionPane.showMessageDialog(this, "No OutPass request found for this Roll Number!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
