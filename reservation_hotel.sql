CREATE DATABASE IF NOT EXISTS reservation_hotel CHARACTER SET utf8mb4;
USE reservation_hotel;
CREATE TABLE IF NOT EXISTS chambre (
 id_chambre INT AUTO_INCREMENT PRIMARY KEY, numero VARCHAR(20) NOT NULL UNIQUE,
 type VARCHAR(50) NOT NULL, prix DECIMAL(10,2) NOT NULL, capacite INT NOT NULL);
CREATE TABLE IF NOT EXISTS client (
 id_client INT AUTO_INCREMENT PRIMARY KEY, nom VARCHAR(80) NOT NULL, prenom VARCHAR(80) NOT NULL,
 email VARCHAR(120) NOT NULL UNIQUE, telephone VARCHAR(30) NOT NULL);
CREATE TABLE IF NOT EXISTS utilisateur (
 id_utilisateur INT AUTO_INCREMENT PRIMARY KEY, login VARCHAR(60) NOT NULL UNIQUE,
 mot_de_passe VARCHAR(255) NOT NULL, role VARCHAR(30) NOT NULL DEFAULT 'EMPLOYE');
CREATE TABLE IF NOT EXISTS reservation (
 id_reservation INT AUTO_INCREMENT PRIMARY KEY, date_debut DATE NOT NULL, date_fin DATE NOT NULL,
 nombre_personnes INT NOT NULL, id_client INT NOT NULL, id_chambre INT NOT NULL,
 CONSTRAINT fk_res_client FOREIGN KEY(id_client) REFERENCES client(id_client),
 CONSTRAINT fk_res_chambre FOREIGN KEY(id_chambre) REFERENCES chambre(id_chambre));
INSERT IGNORE INTO utilisateur(login,mot_de_passe,role) VALUES('admin','admin123','ADMIN');
INSERT IGNORE INTO chambre(numero,type,prix,capacite) VALUES('101','Simple',350,1),('102','Double',550,2),('201','Suite',950,4);