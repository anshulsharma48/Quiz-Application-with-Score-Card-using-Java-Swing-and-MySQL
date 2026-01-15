package com.quizapp.ui;

import com.quizapp.dao.QuestionDAO;
import com.quizapp.dto.QuestionDTO;
import java.awt.*;
import java.util.List;
import javax.swing.*;

public class QuizScreen extends JFrame {

    JLabel lblQuestion;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup group;
    JButton btnNext;

    List<QuestionDTO> questions;
    int index = 0;
    int score = 0;

    public QuizScreen() {

        setTitle("Quiz");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        lblQuestion = new JLabel();
        lblQuestion.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblQuestion, BorderLayout.NORTH);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        JPanel panel = new JPanel(new GridLayout(4, 1));
        panel.add(opt1);
        panel.add(opt2);
        panel.add(opt3);
        panel.add(opt4);

        add(panel, BorderLayout.CENTER);

        btnNext = new JButton("Next");
        add(btnNext, BorderLayout.SOUTH);

        questions = new QuestionDAO().getAllQuestions();

        loadQuestion();

        btnNext.addActionListener(e -> {

            checkAnswer();
            index++;

            if (index < questions.size()) {
                loadQuestion();
            } else {
                new ResultScreen(score, questions.size());
                dispose();
            }
        });

        setVisible(true);
    }

    void loadQuestion() {
        QuestionDTO q = questions.get(index);
        lblQuestion.setText((index + 1) + ". " + q.question);
        opt1.setText(q.option1);
        opt2.setText(q.option2);
        opt3.setText(q.option3);
        opt4.setText(q.option4);
        group.clearSelection();
    }

    void checkAnswer() {
        int selected = 0;
        if (opt1.isSelected()) selected = 1;
        else if (opt2.isSelected()) selected = 2;
        else if (opt3.isSelected()) selected = 3;
        else if (opt4.isSelected()) selected = 4;

        if (selected == questions.get(index).correctOption) {
            score++;
        }
    }
}
