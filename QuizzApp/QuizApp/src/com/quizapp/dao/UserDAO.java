package com.quizapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.quizapp.dto.UserDTO;

public class UserDAO {

    public boolean login(UserDTO user) {

        try {
            Connection con = DB.getConnection();

            PreparedStatement ps =
                con.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?"
                );

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
