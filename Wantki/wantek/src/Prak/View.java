package Prak;

import javax.swing.*;
import java.awt.*;


public class View extends JFrame {


     JTextField loginField;
     JPasswordField hasloField;
     JButton zalogujButton;
     JLabel statusLabel;


    public View() {
        setTitle("System Logowania");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 200);
        setLocationRelativeTo(null);


        loginField = new JTextField(15);
        hasloField = new JPasswordField(15);
        zalogujButton = new JButton("Zaloguj");
        statusLabel = new JLabel(" ");


        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        panel.add(new JLabel("Login:"));
        panel.add(loginField);
        panel.add(new JLabel("Hasło:"));
        panel.add(hasloField);
        panel.add(new JLabel(""));
        panel.add(zalogujButton);
        panel.add(new JLabel("Status:"));
        panel.add(statusLabel);


        add(panel);
    }


    public String getLogin() {
        return loginField.getText();
    }


    public String getHaslo() {
        return new String(hasloField.getPassword());
    }


    public JButton getZalogujButton() {
        return zalogujButton;
    }


    public void ustawStatus(String tekst) {
        statusLabel.setText(tekst);
    }
}