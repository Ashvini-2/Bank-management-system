package bank.management.system;
import java.util.*;
import javax.swing.JOptionPane;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class withdraw_class extends JFrame implements ActionListener {
    String pinnumber;
    JButton button1 , button2;
    TextField textField;
        withdraw_class(String pinnumber) {
            this.pinnumber = pinnumber;

            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
            Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_SMOOTH);
            ImageIcon i3 = new ImageIcon(i2);

            JLabel l3 = new JLabel(i3);
            l3.setBounds(0, 0, 1366, 768);
            add(l3);

            JLabel label1 = new JLabel("Maximum Withdraw Limit is 10,000");
            label1.setBounds(390, 180, 600, 35);
            label1.setForeground(Color.WHITE);
            label1.setFont(new Font("System", Font.BOLD, 22));
            l3.add(label1);

            JLabel label2 = new JLabel("Please enter the amount");
            label2.setBounds(390, 210, 600, 35);
            label2.setForeground(Color.WHITE);
            label2.setFont(new Font("System", Font.BOLD, 22));
            l3.add(label2);

            textField = new TextField();
            textField.setBackground(new Color(0xCCE3C8));
            textField.setFont(new Font("Raleway", Font.BOLD, 22));
            textField.setBounds(390, 260, 320, 35);
            l3.add(textField);

            button1 = new JButton("Withdraw");
            button1.setBackground(new Color(0xCCE3C8));
            button1.setFont(new Font("Raleway", Font.BOLD, 18));
            button1.setBounds(580, 330, 150, 35);
            button1.addActionListener(this);
            l3.add(button1);
            button2 = new JButton("Back");
            button2.setBackground(new Color(0xCCE3C8));
            button2.setFont(new Font("Raleway", Font.BOLD, 18));
            button2.setBounds(580, 380, 150, 35);
            button2.addActionListener(this);
            l3.add(button2);


            setLayout(null);
            setSize(1366, 768);
            setLocationRelativeTo(null); // Center on screen
            setVisible(true);
            setDefaultCloseOperation(EXIT_ON_CLOSE);

        }

    @Override
    public void actionPerformed(ActionEvent e) {


        try {

            String amount = textField.getText();
            Date date = new Date();
            if (e.getSource() == button1) {
                if (textField.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to Withdraw");
                } else {

                    Con c = new Con();
                    ResultSet resultSet = c.statement.executeQuery("select * from bank where pin_number = '" + pinnumber + "'");
                    int balance = 0;
                    while (resultSet.next()) {
                        if (resultSet.getString("type").equals("Deposit")) {
                            balance += Integer.parseInt(resultSet.getString("amount"));
                        } else {
                            balance -= Integer.parseInt(resultSet.getString("amount"));
                        }
                    }
                    if (balance < Integer.parseInt(amount)) {
                        JOptionPane.showMessageDialog(null, "Insufficient Balance");
                        return;
                    }
                    c.statement.executeUpdate("insert into bank values('" + pinnumber + "', '" + date + "', 'withdraw_class', '" + amount + "')");
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Withdrawn Successfully");
                    setVisible(false);
                    new transaction_class(pinnumber);
                }
            } else if (e.getSource() == button2) {
                setVisible(false);
                new transaction_class(pinnumber);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    public static void main(String[] args) {
        new  withdraw_class("");
    }
}
