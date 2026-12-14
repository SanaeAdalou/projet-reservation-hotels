package com.gestionhotel.dao;

import java.sql.*;
import com.gestionhotel.config.DatabaseConnection;

public class AuthDAO {

    public boolean connecter(String email, String password)
            throws SQLException {

        String sql = "SELECT * FROM utilisateur " +
                     "WHERE email=? AND mot_de_passe=?";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();
        }
    }
}