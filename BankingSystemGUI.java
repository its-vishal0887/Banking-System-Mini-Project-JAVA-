import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

class Account {
    int accountNumber;
    String name;
    double balance;
    double dailyLimit = 1000;

    void createAccount(int accNo, String n, double bal) {
        accountNumber = accNo;
        name = n;
        balance = bal;
    }

    void deposit(double amount) {
        balance += amount;
    }

    String withdraw(double amount) {
        if (amount > dailyLimit)
            return "Daily limit exceeded!";
        if (amount > balance)
            return "Insufficient balance!";

        balance -= amount;
        return "Withdrawal successful!";
    }

    double getBalance() {
        return balance;
    }

    String getInfo() {
        return "Account No: " + accountNumber +
                "\nName: " + name +
                "\nBalance: ₹" + balance;
    }

    public void saveToDatabase() {
        try {
            Connection con = DBconnection.getConnection();

            String query = "INSERT INTO accounts(account_number,name,balance) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, accountNumber);
            ps.setString(2, name);
            ps.setDouble(3, balance);

            ps.executeUpdate();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class BankingSystemGUI extends JFrame {

    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);

    Account acc = new Account();

    JTextField tfName, tfAccNo, tfAmount;
    JTextArea outputDisplay;

    Color bgBlack = new Color(10,10,10);
    Color cardGray = new Color(25,25,25);
    Color accentPurple = new Color(147,51,234);
    Color textWhite = new Color(240,240,240);

    BankingSystemGUI() {

        setTitle("WELCOME BANK OF PIMPRI");
        setSize(500,650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // SCREEN 1
        JPanel card1 = new JPanel(new GridBagLayout());
        card1.setBackground(bgBlack);

        JPanel innerCard1 = new JPanel(new GridBagLayout());
        innerCard1.setBackground(cardGray);
        innerCard1.setBorder(BorderFactory.createLineBorder(accentPurple,2));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10,10,10,10);

        JLabel header1 = new JLabel("WELCOME BANK OF PIMPRI");
        header1.setForeground(accentPurple);
        header1.setFont(new Font("Arial",Font.BOLD,22));

        gbc.gridy = 0;
        innerCard1.add(header1, gbc);

        tfName = addInput(innerCard1,"CUSTOMER NAME",1,gbc);
        tfAccNo = addInput(innerCard1,"ACCOUNT NUMBER",3,gbc);
        tfAmount = addInput(innerCard1,"INITIAL DEPOSIT",5,gbc);

        JButton btnCreate = createButton("OPEN ACCOUNT");

        gbc.gridy = 7;
        innerCard1.add(btnCreate, gbc);

        card1.add(innerCard1);

        // SCREEN 2
        JPanel card2 = new JPanel(new GridBagLayout());
        card2.setBackground(bgBlack);

        JPanel innerCard2 = new JPanel(new GridBagLayout());
        innerCard2.setBackground(cardGray);
        innerCard2.setBorder(BorderFactory.createLineBorder(accentPurple,2));

        JLabel header2 = new JLabel("DASHBOARD");
        header2.setForeground(accentPurple);
        header2.setFont(new Font("Arial",Font.BOLD,22));

        gbc.gridy = 0;
        innerCard2.add(header2, gbc);

        outputDisplay = new JTextArea(6,25);
        outputDisplay.setEditable(false);

        gbc.gridy = 1;
        innerCard2.add(new JScrollPane(outputDisplay), gbc);

        JPanel panel = new JPanel(new GridLayout(2,2,10,10));
        panel.setOpaque(false);

        JButton dBtn = createButton("DEPOSIT");
        JButton wBtn = createButton("WITHDRAW");
        JButton bBtn = createButton("BALANCE");
        JButton lBtn = createButton("LOGOUT");

        panel.add(dBtn);
        panel.add(wBtn);
        panel.add(bBtn);
        panel.add(lBtn);

        gbc.gridy = 2;
        innerCard2.add(panel, gbc);

        card2.add(innerCard2);

        mainPanel.add(card1,"Menu");
        mainPanel.add(card2,"Dashboard");

        add(mainPanel);

        btnCreate.addActionListener(e -> {
            try {
                acc.createAccount(
                        Integer.parseInt(tfAccNo.getText()),
                        tfName.getText(),
                        Double.parseDouble(tfAmount.getText())
                );

                outputDisplay.setText("Success!\n" + acc.getInfo());
                cardLayout.show(mainPanel,"Dashboard");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"Invalid Input");
            }
        });

        dBtn.addActionListener(e -> transaction("Deposit"));
        wBtn.addActionListener(e -> transaction("Withdraw"));

        bBtn.addActionListener(e ->
                outputDisplay.setText("Balance: ₹" + acc.getBalance()));

        lBtn.addActionListener(e -> {
            acc.saveToDatabase();
            JOptionPane.showMessageDialog(this,"Saved To Database");
            cardLayout.show(mainPanel,"Menu");
        });

        setVisible(true);
    }

    JTextField addInput(JPanel p,String text,int row,GridBagConstraints gbc) {

        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);

        gbc.gridy = row;
        p.add(lbl,gbc);

        JTextField tf = new JTextField(20);

        gbc.gridy = row + 1;
        p.add(tf,gbc);

        return tf;
    }

    JButton createButton(String text) {

        JButton btn = new JButton(text);
        btn.setBackground(accentPurple);
        btn.setForeground(Color.WHITE);

        return btn;
    }

    void transaction(String type) {

        try {
            String val = JOptionPane.showInputDialog("Enter Amount:");

            double amt = Double.parseDouble(val);

            if(type.equals("Deposit"))
                acc.deposit(amt);
            else
                outputDisplay.setText(acc.withdraw(amt));

            outputDisplay.append("\n" + acc.getInfo());

        } catch(Exception e) {
            JOptionPane.showMessageDialog(this,"Invalid Amount");
        }
    }

    public static void main(String[] args) {
        new BankingSystemGUI();
    }
}