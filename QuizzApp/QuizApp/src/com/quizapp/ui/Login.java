package com.quizapp.ui;

import javax.swing.*;
import java.awt.*;

import com.quizapp.dao.UserDAO;
import com.quizapp.dto.UserDTO;

public class Login extends JFrame {

    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnLogin;

    public Login() {

        setTitle("Quiz Login");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));
        setResizable(false);

        add(new JLabel("Username"));
        txtUser = new JTextField();
        add(txtUser);

        add(new JLabel("Password"));
        txtPass = new JPasswordField();
        add(txtPass);

        add(new JLabel());
        btnLogin = new JButton("Login");
        add(btnLogin);

        btnLogin.addActionListener(e -> {

            UserDTO user = new UserDTO();
            user.setUsername(txtUser.getText());
            user.setPassword(new String(txtPass.getPassword()));

            UserDAO dao = new UserDAO();

            if (dao.login(user)) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                new QuizScreen();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
