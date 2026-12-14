package com.gestionhotel.dao;

import java.sql.*;
import java.util.*;
import com.gestionhotel.config.DatabaseConnection;
import com.gestionhotel.model.Reservation;

public class ReservationDAO {

    public void ajouter(Reservation r) throws SQLException {

        if (r.getDateDebut() == null ||
            r.getDateFin() == null ||
            !r.getDateFin().after(r.getDateDebut())) {
            throw new SQLException("Dates invalides !");
        }

        String verification =
            "SELECT COUNT(*) FROM reservation " +
            "WHERE chambre_id=? AND statut <> 'ANNULEE' " +
            "AND date_debut < ? AND date_fin > ?";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(verification)) {

            ps.setInt(1, r.getChambreId());
            ps.setDate(2, r.getDateFin());
            ps.setDate(3, r.getDateDebut());

            ResultSet rs = ps.executeQuery();
            rs.next();

            if (rs.getInt(1) > 0) {
                throw new SQLException("Chambre non disponible !");
            }
        }

        String sql = "INSERT INTO reservation " +
            "(client_id,chambre_id,date_debut,date_fin,statut) " +
            "VALUES(?,?,?,?,?)";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, r.getClientId());
            ps.setInt(2, r.getChambreId());
            ps.setDate(3, r.getDateDebut());
            ps.setDate(4, r.getDateFin());
            ps.setString(5, r.getStatut());

            ps.executeUpdate();
        }
    }

    public List<Reservation> lister() throws SQLException {

        List<Reservation> liste = new ArrayList<>();

        String sql = "SELECT * FROM reservation ORDER BY id DESC";

        try (Connection cn = DatabaseConnection.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Reservation r = new Reservation();

                r.setId(rs.getInt("id"));
                r.setClientId(rs.getInt("client_id"));
                r.setChambreId(rs.getInt("chambre_id"));
                r.setDateDebut(rs.getDate("date_debut"));
                r.setDateFin(rs.getDate("date_fin"));
                r.setStatut(rs.getString("statut"));

                liste.add(r);
            }
        }

        return liste;
    }

    public void supprimer(int id) throws SQLException {

        String sql = "DELETE FROM reservation WHERE id=?";

        try (Connection cn = DatabaseConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}