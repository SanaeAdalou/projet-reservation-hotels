package com.gestionhotel.dao;

import java.sql.*;
import java.util.*;
import com.gestionhotel.config.DatabaseConnection;
import com.gestionhotel.model.Chambre;

public class ChambreDAO {

    public void ajouter(Chambre c) throws SQLException {

        String sql = "INSERT INTO chambre(numero,type,prix,capacite,statut) VALUES(?,?,?,?,?)";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, c.getNumero());
            ps.setString(2, c.getType());
            ps.setDouble(3, c.getPrix());
            ps.setInt(4, c.getCapacite());
            ps.setString(5, c.getStatut());

            ps.executeUpdate();
        }
    }

    public List<Chambre> lister() throws SQLException {

        List<Chambre> liste = new ArrayList<>();

        String sql = "SELECT * FROM chambre";

        try (Connection cn = DatabaseConnection.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Chambre c = new Chambre();

                c.setId(rs.getInt("id"));
                c.setNumero(rs.getString("numero"));
                c.setType(rs.getString("type"));
                c.setPrix(rs.getDouble("prix"));
                c.setCapacite(rs.getInt("capacite"));
                c.setStatut(rs.getString("statut"));

                liste.add(c);
            }
        }

        return liste;
    }

    public void supprimer(int id) throws SQLException {

        String sql = "DELETE FROM chambre WHERE id=?";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}