package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {
    JButton button1,button2,button3,button4,button5,button6,button7;
    String pinnumber;
    FastCash(String pinnumber) {
        this.pinnumber = pinnumber;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
        Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1366, 768);
        add(l3);

        JLabel label = new JLabel("Please select withdrawal amount");
        label.setBounds(400, 150, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label);

        button1 = new JButton("Rs. 100");
        button1.setBackground(new Color(0xCCE3C8));
        button1.setBounds(375, 245, 150, 32);
        button1.addActionListener(this);
        l3.add(button1);

        button2 = new JButton("Rs. 500");
        button2.setBackground(new Color(0xCCE3C8));
        button2.setBounds(575, 245, 150, 32);
        button2.addActionListener(this);
        l3.add(button2);

        button3 = new JButton("Rs. 1000");
        button3.setBackground(new Color(0xCCE3C8));
        button3.setBounds(375, 295, 150, 32);
        button3.addActionListener(this);
        l3.add(button3);

        button4 = new JButton("Rs. 2000");
        button4.setBackground(new Color(0xCCE3C8));
        button4.setBounds(575, 295, 150, 32);
        button4.addActionListener(this);
        l3.add(button4);

        button5 = new JButton("Rs. 5000");
        button5.setBackground(new Color(0xCCE3C8));
        button5.setBounds(375, 345, 150, 32);
        button5.addActionListener(this);
        l3.add(button5);

        button6 = new JButton("Rs. 10000");
        button6.setBackground(new Color(0xCCE3C8));
        button6.setBounds(575, 345, 150, 32);
        button6.addActionListener(this);
        l3.add(button6);

        button7 = new JButton("Back");
        button7.setBackground(new Color(0xCCE3C8));
        button7.setBounds(575, 395, 150, 30);
        button7.addActionListener(this);
        l3.add(button7);



        setLayout(null);
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button7){
            setVisible(false);
            new transaction_class(pinnumber);
        } else {
            String amount = ((JButton)e.getSource()).getText().substring(4);
            Con c = new Con();
            Date d = new Date();
            try {
                ResultSet resultSet = c.statement.executeQuery("select * from bank where pin_number = '" + pinnumber + "'");
                int balance = 0;
                while (resultSet.next()) {
                    if (resultSet.getString("type").equals("Deposit")) {
                        balance += Integer.parseInt(resultSet.getString("amount"));
                    } else {
                        balance -= Integer.parseInt(resultSet.getString("amount"));
                    }
                }String num ="17";

                if (e.getSource() != button7 && balance<Integer.parseInt(amount)) {
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }

                c.statement.executeUpdate("insert into bank values('"+pinnumber+"', '"+d+"', 'withdraw_class', '"+amount+"')");
                JOptionPane.showMessageDialog(null, "Rs. "+amount+" Withdrawn Successfully");

        }catch (Exception ex){
                ex.printStackTrace();
    }
        setVisible(false);
        new transaction_class(pinnumber);
    }}
    public static void main(String[] args) {
        new FastCash("");
    }
}
