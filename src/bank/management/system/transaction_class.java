package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class transaction_class extends JFrame implements ActionListener {
    JButton button1, button2, button3, button4, button5, button6, button7;
    String pinnumber;

    transaction_class(String pinnumber) {
        this.pinnumber = pinnumber;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
        Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1366, 768);
        add(l3);

        JLabel label = new JLabel("Please select your Transaction");
        label.setBounds(410, 150, 700, 35);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label);

        button1 = new JButton("Deposit");
        button1.setBackground(new Color(0xCCE3C8));
        button1.setBounds(375, 250, 150, 32);
        button1.addActionListener(this);
        l3.add(button1);

        button2 = new JButton("Withdraw");
        button2.setBackground(new Color(0xCCE3C8));
        button2.setBounds(575, 245, 150, 32);
        button2.addActionListener(this);
        l3.add(button2);

        button3 = new JButton("Fast Cash");
        button3.setBackground(new Color(0xCCE3C8));
        button3.setBounds(375, 300, 150, 32);
        button3.addActionListener(this);
        l3.add(button3);

        button4 = new JButton("Mini Statement");
        button4.setBackground(new Color(0xCCE3C8));
        button4.setBounds(575, 295, 150, 32);
        button4.addActionListener(this);
        l3.add(button4);

        button5 = new JButton("Pin Change");
        button5.setBackground(new Color(0xCCE3C8));
        button5.setBounds(375, 350, 150, 32);
        button5.addActionListener(this);
        l3.add(button5);

        button6 = new JButton("Balance Enquiry");
        button6.setBackground(new Color(0xCCE3C8));
        button6.setBounds(575, 345, 150, 32);
        button6.addActionListener(this);
        l3.add(button6);

        button7 = new JButton("Exit");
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
        if (e.getSource() == button1) {
            new Deposit(pinnumber);
            setVisible(false);
        } else if (e.getSource() == button7) {
            System.exit(0);
        } else if (e.getSource()==button2) {
            new withdraw_class(pinnumber);
            setVisible(false);
        }else if(e.getSource()==button6) {
            new BalanceEnquiry(pinnumber);
            setVisible(false);
        } else if (e.getSource() == button3) {
            new FastCash(pinnumber);
            setVisible(false);
        }else if(e.getSource()==button5) {
            new pin_change(pinnumber);
            setVisible(false);
        }else if(e.getSource()==button4) {
            new ministatement(pinnumber);
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new transaction_class("");
    }
}