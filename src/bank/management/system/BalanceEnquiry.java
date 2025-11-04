package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {
    JLabel label2;
    String pinnumber;
    JButton button1;
    BalanceEnquiry(String pinnumber) {
        this.pinnumber = pinnumber;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
        Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1366, 768);
        add(l3);

        JLabel label1 = new JLabel("Your Current Account Balance is Rs. ");
        label1.setBounds(360, 180, 600, 35);
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label1);

        label2 = new JLabel();
        label2.setBounds(360, 210, 600, 35);
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label2);


        button1 = new JButton("Back");
        button1.setBackground(new Color(0xCCE3C8));
        button1.setFont(new Font("Raleway", Font.BOLD, 18));
        button1.setBounds(580, 386, 150, 35);
        button1.addActionListener(this);
        l3.add(button1);

        int balance = 0;
        try {
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin_number = '" + pinnumber + "'");
            while (resultSet.next()) {
                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                } else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        label2.setText("" + balance);

        setLayout(null);
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new transaction_class(pinnumber);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
}
