package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class pin_change extends JFrame implements ActionListener {
    String pinnumber;
    JButton button1, button2;
    JPasswordField p1, p2;

    pin_change(String pinnumber) {
        this.pinnumber = pinnumber;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
        Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1366, 768);
        l3.setLayout(null);
        add(l3);

        JLabel label1 = new JLabel("CHANGE YOUR PIN");
        label1.setBounds(450, 150, 400, 35);
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 24));
        l3.add(label1);

        JLabel label2 = new JLabel("New PIN:");
        label2.setBounds(380, 230, 200, 35);
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label2);

        p1 = new JPasswordField();
        p1.setBackground(new Color(0x2A7F7F));
        p1.setFont(new Font("Raleway", Font.BOLD, 22));
        p1.setBounds(590, 230, 150, 35);
        l3.add(p1);

        JLabel label3 = new JLabel("Re-Enter New PIN:");
        label3.setBounds(380, 280, 200, 35);
        label3.setForeground(Color.WHITE);
        label3.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label3);

        p2 = new JPasswordField();
        p2.setBackground(new Color(0x2A7F7F));
        p2.setFont(new Font("Raleway", Font.BOLD, 22));
        p2.setBounds(590, 280, 150, 35);
        l3.add(p2);

        button1 = new JButton("CHANGE");
        button1.setBackground(new Color(0x2A7F7F));
        button1.setForeground(Color.WHITE);
        button1.setFont(new Font("Raleway", Font.BOLD, 18));
        button1.setBounds(590, 330, 150, 35);
        button1.addActionListener(this);
        l3.add(button1);

        button2 = new JButton("BACK");
        button2.setBackground(new Color(0x2A7F7F));
        button2.setForeground(Color.WHITE);
        button2.setFont(new Font("Raleway", Font.BOLD, 18));
        button2.setBounds(590, 380, 150, 35);
        button2.addActionListener(this);
        l3.add(button2);

        setLayout(null);
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            String pin1 = new String(p1.getPassword());
            String pin2 = new String(p2.getPassword());

        if(!pin1.equals(pin2)){
            JOptionPane.showMessageDialog(null, "Entered PIN does not match");
            return;}
        if(e.getSource()==button1){
            if(p1.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Entered PIN is empty");
                return;
            }
            if(p2.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Re-Entered PIN is empty");
                return;
            }
                Con c = new Con();
            String query1 = "UPDATE bank SET pin_number = '"+pin1+"' WHERE pin_number = '"+pinnumber+"'"; // bank table uses pin_number
            String query2 = "UPDATE login1 SET pin = '"+pin1+"' WHERE pin = '"+pinnumber+"'";            // login1 uses pin
            String query3 = "UPDATE signup3 SET pin = '"+pin1+"' WHERE pin = '"+pinnumber+"'";           // signup3 uses pin

            c.statement.executeUpdate(query1);
                c.statement.executeUpdate(query2);
                c.statement.executeUpdate(query3);
                JOptionPane.showMessageDialog(null, "PIN changed successfully");
                setVisible(false);
                new transaction_class(pin1);

        } else if (e.getSource()==button2) {
            new transaction_class(pinnumber);
            setVisible(false);
            
        }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }



    public static void main(String[] args) {
        new pin_change("");
    }
}
