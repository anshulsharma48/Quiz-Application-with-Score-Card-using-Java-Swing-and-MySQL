package com.quizapp.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.quizapp.dto.QuestionDTO;

public class QuestionDAO {

    public List<QuestionDTO> getAllQuestions() {

        List<QuestionDTO> list = new ArrayList<>();

        try {
            Connection con = DB.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM questions");

            while (rs.next()) {
                QuestionDTO q = new QuestionDTO();
                q.question = rs.getString("question");
                q.option1 = rs.getString("option1");
                q.option2 = rs.getString("option2");
                q.option3 = rs.getString("option3");
                q.option4 = rs.getString("option4");
                q.correctOption = rs.getInt("correct_option");

                list.add(q);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
