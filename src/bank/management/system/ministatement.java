package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ministatement extends JFrame {

    String pinnumber;
    JButton button1;

    ministatement(String pinnumber) {
        this.pinnumber = pinnumber;
        getContentPane().setBackground(new Color(243, 132, 132));
        setLayout(null);
        setSize(400, 600);
        setLocationRelativeTo(null);

        JLabel label1 = new JLabel();
        label1.setBounds(20, 140, 350, 200);
        label1.setFont(new Font("System", Font.PLAIN, 14));
        add(label1);

        JLabel label2 = new JLabel("SA3 Bank");
        label2.setBounds(150, 20, 200, 20);
        label2.setFont(new Font("System", Font.BOLD, 16));
        add(label2);

        JLabel label3 = new JLabel("");
        label3.setBounds(20, 80, 300, 20);
        label3.setFont(new Font("System", Font.PLAIN, 16));
        add(label3);

        JLabel label4 = new JLabel("");
        label4.setBounds(20, 400, 300, 20);
        label4.setFont(new Font("System", Font.PLAIN, 16));
        add(label4);

        try {
            Con c = new Con();
            ResultSet rs = c.statement.executeQuery("SELECT * FROM login1 WHERE pin = '" + pinnumber + "'");
            if (rs.next()) {
                String cardNumber = rs.getString("card_number");
                label3.setText("Card Number: " + cardNumber.substring(0, 4) + "XXXXXXXX" + cardNumber.substring(12));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            Con c = new Con();
            int balance = 0;
            ResultSet rs = c.statement.executeQuery("SELECT * FROM bank WHERE pin_number = '" + pinnumber + "'");

            StringBuilder transactionText = new StringBuilder("<html>");
            while (rs.next()) {
                String date = rs.getString("date");
                String type = rs.getString("type");
                String amount = rs.getString("amount");

                transactionText.append(date).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(type).append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;")
                        .append(amount).append("<br><br>");

                if (type.equalsIgnoreCase("Deposit")) {
                    balance += Integer.parseInt(amount);
                } else {
                    balance -= Integer.parseInt(amount);
                }
            }
            transactionText.append("</html>");
            label1.setText(transactionText.toString());
            label4.setText("Your total Balance is Rs. " + balance);
        } catch (Exception e) {
            e.printStackTrace();
        }

        button1 = new JButton("Exit");
        button1.setBackground(Color.BLACK);
        button1.setForeground(Color.WHITE);
        button1.setBounds(20, 500, 100, 25);
        button1.addActionListener(e -> setVisible(false));
        add(button1);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new ministatement("1234");
    }
}
