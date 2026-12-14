package com.gestionhotel.config;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        try {
            Connection cn =
                DatabaseConnection.getConnection();

            System.out.println("Connexion réussie !");
            cn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}