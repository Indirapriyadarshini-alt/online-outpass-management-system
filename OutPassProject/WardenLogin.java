import javax.swing.*;
public class WardenLogin extends JFrame
 {
public WardenLogin()
{
setTitle("Warden Login");
setSize(300, 200);
setLayout(null);
setLocationRelativeTo(null);
JLabel pass = new JLabel("Password:");
pass.setBounds(30, 40, 100, 30);
add(pass);
JPasswordField pf = new JPasswordField();
pf.setBounds(120, 40, 120, 30);
add(pf);
JButton login = new JButton("Login");
login.setBounds(100, 100, 100, 30);
add(login);
login.addActionListener(e -> {
if (new String(pf.getPassword()).equals("1234")) 
{
new WardenPanel().setVisible(true);
dispose();
} else {
JOptionPane.showMessageDialog(this, "Incorrect Password!");
        }
    });
 }
}
