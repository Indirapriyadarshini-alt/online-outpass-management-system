import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class WardenPanel extends JFrame {

    DefaultListModel<String> listModel = new DefaultListModel<>();
    JList<String> list = new JList<>(listModel);
    java.util.List<String> lines = new ArrayList<>();

    public WardenPanel() {
        setTitle("Warden Approval Panel");
        setSize(500, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        loadData();

        JScrollPane pane = new JScrollPane(list);
        pane.setBounds(30, 30, 420, 250);
        add(pane);

        JButton approve = new JButton("Approve");
        approve.setBounds(80, 300, 120, 40);
        add(approve);

        JButton reject = new JButton("Reject");
        reject.setBounds(260, 300, 120, 40);
        add(reject);

        approve.addActionListener(e -> updateStatus("Approved"));
        reject.addActionListener(e -> updateStatus("Rejected"));
    }

    void loadData() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("requests.txt"));
            String l;
            while ((l = br.readLine()) != null) {
                lines.add(l);
                listModel.addElement(l);
            }
            br.close();
        } catch (Exception e) {}
    }

    void updateStatus(String newStatus) {
        int index = list.getSelectedIndex();
        if (index == -1) return;

        String[] parts = lines.get(index).split(",");
        parts[5] = newStatus; // update status

        String updated = String.join(",", parts);
        lines.set(index, updated);

        // rewrite entire file
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("requests.txt"));
            for (String s : lines) {
                bw.write(s);
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {}

        listModel.set(index, updated);
    }
}
