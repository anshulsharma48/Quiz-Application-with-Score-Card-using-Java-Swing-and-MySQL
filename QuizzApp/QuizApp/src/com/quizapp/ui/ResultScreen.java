package com.quizapp.ui;

import java.awt.*;
import javax.swing.*;

public class ResultScreen extends JFrame {

    public ResultScreen(int score, int total) {

        setTitle("Result");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lbl =
            new JLabel("Score: " + score + " / " + total,
                SwingConstants.CENTER);

        lbl.setFont(new Font("Arial", Font.BOLD, 18));
        add(lbl);

        setVisible(true);
    }
}
