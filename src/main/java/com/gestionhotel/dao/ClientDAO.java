package com.gestionhotel.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.gestionhotel.config.DatabaseConnection;
import com.gestionhotel.model.Client;

public class ClientDAO {

    public void ajouter(Client c) throws SQLException {

        String sql = "INSERT INTO client (nom, prenom, telephone, email) VALUES (?, ?, ?, ?)";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getEmail());

            ps.executeUpdate();
        }
    }

    public List<Client> lister() throws SQLException {

        List<Client> liste = new ArrayList<>();

        String sql = "SELECT * FROM client";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Client c = new Client();

                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setTelephone(rs.getString("telephone"));
                c.setEmail(rs.getString("email"));

                liste.add(c);
            }
        }

        return liste;
    }

    public void supprimer(int id) throws SQLException {

        String sql = "DELETE FROM client WHERE id = ?";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}