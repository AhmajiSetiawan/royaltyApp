/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui.login;

import service.AuthService;

import javax.swing.*;
import java.awt.*;
/**
 *
 * @author AhmajiST
 */
public class Login extends JFrame {
    
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JCheckBox cbShowPassword;
    private final AuthService authService = new AuthService();
    
    public Login() {
        
         initUI();
    }
    
    private void initUI() {
        
        setTitle("Royalty Management System");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        
        JPanel mainPanel = new JPanel();
        
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setLayout(new GridLayout(0, 1, 10, 10));
        
        JLabel title = new JLabel("Login");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        
        btnLogin = new JButton("Login");
        
        cbShowPassword = new JCheckBox("Tampilkan");
        cbShowPassword.setBackground(new Color(30, 30, 30));
        cbShowPassword.setForeground(Color.WHITE);
        
        cbShowPassword.addActionListener(e -> {
            if(cbShowPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            
            } else {
                txtPassword.setEchoChar('•');
            }
        });
        
         btnLogin.addActionListener(e -> {
            loginProcess();
        });
         
        mainPanel.add(title);
        mainPanel.add(new JLabel("Username"));
        mainPanel.add(new JLabel("Password"));
        
        mainPanel.add(txtUsername);
        mainPanel.add(txtPassword);
        
        mainPanel.add(cbShowPassword);
        mainPanel.add(btnLogin);

        add(mainPanel);
    }
    
    private void loginProcess() {
        
        String username = txtUsername.getText();
        String password = String.valueOf(txtPassword.getPassword());
        
        if(username.isEmpty()) {
             JOptionPane.showMessageDialog(this, "Username dan password wajib diisi!");
             
             return;
        }
        
        boolean login = authService.login(username, password);
        
        if(login) {
            JOptionPane.showMessageDialog(this, "Login berhasil");
            
//            new Login().setVisible(true);
//            dispose();
        } else {
        
             JOptionPane.showMessageDialog(this, "Username / password salah");
        }
    }
}
