import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Main{
    public static BankAccount account = new BankAccount("0,0");

    public static void closeFrame(JFrame frame){
        frame.dispose();
        bankFrame();
    }

    public static void replenishmentFrame(JFrame frame1){
        frame1.dispose();
        JFrame frame = new JFrame();
        frame.setBounds(700, 100, 500, 800);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                closeFrame(frame);
            }
        });

        frame.getContentPane().setBackground(Color.GRAY);

        frame.setLayout(null);

        JLabel sum = new JLabel("Введите сумму пополненя");
        sum.setFont(new Font("Arial", Font.PLAIN, 18));
        sum.setBounds(130, 20, 240, 30);
        sum.setForeground(Color.WHITE);

        JPasswordField inputSum = new JPasswordField();
        inputSum.setBounds(150, 60, 200, 40);
        inputSum.setFont(new Font("Arial", Font.PLAIN, 20));
        

        frame.add(inputSum);
        frame.add(sum);
        frame.setVisible(true);
    }

    public static void withdrawalFrame(){
        
    }

    public static void bankAccountFrame(BankAccount account){
        JFrame frame = new JFrame();
        frame.setBounds(700, 100, 500, 800);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e){
                closeFrame(frame);
            }
        });
        frame.getContentPane().setBackground(Color.GRAY);

        frame.setLayout(null);

        JLabel accountBalans = new JLabel(account.getBalans());
        accountBalans.setFont(new Font("Arial", Font.PLAIN, 22));
        accountBalans.setForeground(Color.WHITE);
        accountBalans.setBounds(220, 20, 100, 30);

        JButton replenishmentBtn = new JButton("пополнить");
        replenishmentBtn.setBounds(40, 70, 160, 30);
        replenishmentBtn.addActionListener(e -> {
            replenishmentFrame(frame);
        });

        JButton withdrawalBtn = new JButton("перевести/оплатить");
        withdrawalBtn.setBounds(280, 70, 160, 30);
        withdrawalBtn.addActionListener(e -> {
            withdrawalFrame();
        });

        frame.add(accountBalans);
        frame.add(replenishmentBtn);
        frame.add(withdrawalBtn);
        frame.setVisible(true);
    }

    public static void bankFrame(){
        JFrame frame = new JFrame();
        frame.setBounds(700, 100, 500, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.GRAY);

        JPanel balansPanel = new JPanel();
        balansPanel.setBackground(new Color(43, 40, 40, 255));
        balansPanel.setBounds(10, 90, 465, 50);
        balansPanel.setLayout(null);

        String balans = new String(String.valueOf(account.getBalans()));

        frame.setLayout(null);

        JButton btnAccount = new JButton(balans);
        btnAccount.setBounds(30, 100, 430, 20);
        btnAccount.setForeground(Color.WHITE);
        btnAccount.setBackground(new Color(43, 40, 40, 255));
        btnAccount.setBorderPainted(false);
        btnAccount.setHorizontalAlignment(SwingConstants.LEFT);

        btnAccount.addActionListener (e-> {
            frame.dispose();
            bankAccountFrame(account);
        });

        frame.add(balansPanel);
        frame.add(btnAccount);
        frame.setVisible(true);
    }

    public void main(String[] ascr){
        JFrame frame = new JFrame("");
        frame.setBounds(700, 250, 500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.GRAY);

        frame.setLayout(null);

        JLabel firstText = new JLabel("Создайте пин-код");
        firstText.setBounds(160, 20, 300, 50);
        firstText.setFont(new Font("Arial", Font.PLAIN, 18));
        firstText.setForeground(Color.WHITE);

        JLabel secondText = new JLabel("Повторите пин-код");
        secondText.setBounds(160, 130, 300, 50);
        secondText.setFont(new Font("Arial", Font.PLAIN, 18));
        secondText.setForeground(Color.WHITE);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(150, 60, 200, 40);
        pinField.setFont(new Font("Arial", Font.PLAIN, 20));

        JPasswordField confirmPinFeild = new JPasswordField();
        confirmPinFeild.setBounds(150, 170, 200, 40);
        confirmPinFeild.setFont(new Font("Arial", Font.PLAIN, 20));

        pinField.setDocument(new javax.swing.text.PlainDocument(){
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                throws javax.swing.text.BadLocationException {
                if (str != null && str.matches("\\d+") && getLength() + str.length() <= 4){
                    super.insertString(offs, str, a);
                }
            }
        });

        confirmPinFeild.setDocument(new javax.swing.text.PlainDocument(){
            @Override
            public void insertString(int offs, String str, javax.swing.text.AttributeSet a)
                    throws javax.swing.text.BadLocationException {
                if (str != null && str.matches("\\d+") && getLength() + str.length() <= 4){
                    super.insertString(offs, str, a);
                }
            }
        });

        JButton save = new JButton("сохранить");
        save.setBounds(150, 250, 200, 30);

        save.addActionListener(e -> {
            if (new String(pinField.getPassword()).length() == 4 && new String(pinField.getPassword()).equals(new String(confirmPinFeild.getPassword()))){
                char[] pinChar = pinField.getPassword();
                String pinString = new String(pinChar);
                int pinCode = Integer.parseInt(pinString);

                frame.dispose();

                BankCard card = new BankCard(pinCode);

                bankFrame();
            }
            else if (new String(pinField.getPassword()).length() != 4) {
                JOptionPane.showMessageDialog(frame, "неверная длина пин-кода");
            }
            else {
                JOptionPane.showMessageDialog(frame, "пин-коды не совпадают");
                pinField.setText("");
                confirmPinFeild.setText("");
            }
        });

        frame.add(firstText);
        frame.add(pinField);
        frame.add(secondText);
        frame.add(confirmPinFeild);
        frame.add(save);
        frame.setVisible(true);
    }
}