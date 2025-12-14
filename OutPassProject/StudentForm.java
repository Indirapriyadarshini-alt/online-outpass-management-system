import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class StudentForm extends JFrame
 {
JTextField nameField, rollField, reasonField, outField, inField;
public StudentForm()
 {
JButton checkStatusBtn = new JButton("Check OutPass Status");
checkStatusBtn.setBounds(100, 380, 180, 30);
add(checkStatusBtn);
checkStatusBtn.addActionListener(e -> new StatusCheck().setVisible(true));
setTitle("Student OutPass Request");
setSize(400, 450);
setLocationRelativeTo(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
setLayout(null);
JLabel title = new JLabel("Online OutPass Request", SwingConstants.CENTER);
title.setBounds(50, 20, 300, 30);
title.setFont(new Font("Arial", Font.BOLD, 18));
add(title);
JLabel name = new JLabel("Name:");
name.setBounds(50, 80, 100, 30);
add(name);
nameField = new JTextField();
nameField.setBounds(150, 80, 180, 30);
add(nameField);
JLabel roll = new JLabel("Roll No:");
roll.setBounds(50, 130, 100, 30);
add(roll);
rollField = new JTextField();
rollField.setBounds(150, 130, 180, 30);
add(rollField);
JLabel reason = new JLabel("Reason:");
reason.setBounds(50, 180, 100, 30);
add(reason);
reasonField = new JTextField();
reasonField.setBounds(150, 180, 180, 30);
add(reasonField);
JLabel out = new JLabel("Out Time:");
out.setBounds(50, 230, 100, 30);
add(out);
outField = new JTextField();
outField.setBounds(150, 230, 180, 30);
add(outField);
JLabel in = new JLabel("In Time:");
in.setBounds(50, 280, 100, 30);
add(in);
inField = new JTextField();
inField.setBounds(150, 280, 180, 30);
add(inField);
JButton submit = new JButton("Generate OutPass");
submit.setBounds(100, 340, 180, 40);
add(submit);
submit.addActionListener(e -> saveRequest());
JButton wardenBtn = new JButton("Warden Login");
wardenBtn.setBounds(120, 390, 150, 30);
add(wardenBtn);
wardenBtn.addActionListener(e -> new WardenLogin().setVisible(true));
 }
void saveRequest() 
{
try {
BufferedWriter bw = new BufferedWriter(new FileWriter("requests.txt", true));
String line = nameField.getText() + "," +
rollField.getText() + "," +
reasonField.getText() + "," +
outField.getText() + "," +
inField.getText() + ",Pending";
bw.write(line);
bw.newLine();
bw.close();
JOptionPane.showMessageDialog(this, "OutPass Request Sent to Warden!");
new OutPassCard(nameField.getText(), rollField.getText(),
reasonField.getText(), outField.getText(),
inField.getText(), "Pending").setVisible(true);
} catch (Exception ex) {
ex.printStackTrace();
   }
 }
public static void main(String[] args)
 {
  new StudentForm().setVisible(true);
   }
}
