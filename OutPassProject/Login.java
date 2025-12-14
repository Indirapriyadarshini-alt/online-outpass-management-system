import javax.swing.*;
public class Login extends JFrame
{
JTextField userField;
JPasswordField passField;
public Login() 
{
setTitle("Warden Login");
setSize(350, 220);
setLayout(null);
setLocationRelativeTo(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
JLabel title = new JLabel("Warden Login", SwingConstants.CENTER);
title.setBounds(50, 10, 250, 30);
title.setFont(title.getFont().deriveFont(16f));
add(title);
JLabel user = new JLabel("Username:");
user.setBounds(40, 60, 100, 30);
add(user);
userField = new JTextField();
userField.setBounds(150, 60, 150, 30);
add(userField);
JLabel pass = new JLabel("Password:");
pass.setBounds(40, 100, 100, 30);
add(pass);
passField = new JPasswordField();
passField.setBounds(150, 100, 150, 30);
add(passField);
JButton loginBtn = new JButton("Login");
loginBtn.setBounds(110, 140, 120, 30);
add(loginBtn);
loginBtn.addActionListener(e -> checkLogin());
 }
void checkLogin()
{
String username = userField.getText();
String password = new String(passField.getPassword());
if (username.equals("warden") && password.equals("1234"))
 {
JOptionPane.showMessageDialog(this, "Login Successful!");
new WardenPanel().setVisible(true);
dispose();
 } else {
JOptionPane.showMessageDialog(this, "Invalid username or password!");
    }
 }
public static void main(String[] args) {
new Login().setVisible(true);
    }
}
