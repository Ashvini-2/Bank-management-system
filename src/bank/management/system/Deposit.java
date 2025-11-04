package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {
    String pin;
    JButton button1 , button2;
    TextField textField;
    Deposit(String pin){
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm.png"));
        Image i2 = i1.getImage().getScaledInstance(1366, 768, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);

        JLabel l3 = new JLabel(i3);
        l3.setBounds(0, 0, 1366, 768);
        add(l3);

        JLabel label1 = new JLabel("Enter the amount you want to Deposit");
        label1.setBounds(360, 180, 400, 35);
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 22));
        l3.add(label1);
        textField = new TextField();
        textField.setBackground(new Color(0xCCE3C8));
        textField.setFont(new Font("Raleway", Font.BOLD, 22));
        textField.setBounds(390, 230, 320, 35);
        l3.add(textField);

        button1 = new JButton("Deposit");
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
            if(e.getSource() == button1) {
                if(textField.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to Deposit");
                }
                else {
                   Con c = new Con();
                   c.statement.executeUpdate("insert into bank values('"+pin+"', '"+date+"', 'Deposit', '"+amount+"')");
                    JOptionPane.showMessageDialog(null, "Rs. "+amount+" Deposited Successfully");
                    setVisible(false);
                    new transaction_class(pin);

                }
                }else if(e.getSource() == button2) {
                setVisible(false);
                new transaction_class(pin);
            }
        }
        catch(Exception E) {
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Deposit("");
    }}

