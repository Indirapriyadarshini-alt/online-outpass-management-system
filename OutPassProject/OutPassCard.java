import javax.swing.*;
import java.awt.*;
public class OutPassCard extends JFrame
{
public OutPassCard(String name, String roll, String reason,
                  String outTime, String inTime, String status)
 {
   setTitle("OutPass Card");
   setSize(350, 350);
  setLayout(null);
  setLocationRelativeTo(null);
 JPanel card = new JPanel();
 card.setBounds(20, 20, 300, 260);
 card.setBackground(Color.WHITE);
card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
card.setLayout(new GridLayout(6, 1));
card.add(new JLabel("Name: " + name));
 card.add(new JLabel("Roll No: " + roll));
 card.add(new JLabel("Reason: " + reason));
  card.add(new JLabel("Out Time: " + outTime));
 card.add(new JLabel("In Time: " + inTime));
  card.add(new JLabel("Status: " + status));
add(card);
    }
}
