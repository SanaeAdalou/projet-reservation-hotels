CREATE DATABASE IF NOT EXISTS gestion_hotel;
USE gestion_hotel;

-- Table des utilisateurs
CREATE TABLE utilisateur (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    role ENUM('ADMIN','USER') NOT NULL
);

-- Table des clients
CREATE TABLE client (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    telephone VARCHAR(20) NOT NULL,
    email VARCHAR(150) UNIQUE
);

-- Table des chambres
CREATE TABLE chambre (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero VARCHAR(20) NOT NULL UNIQUE,
    type VARCHAR(50) NOT NULL,
    prix DECIMAL(10,2) NOT NULL,
    capacite INT NOT NULL,
    statut ENUM('DISPONIBLE','MAINTENANCE') DEFAULT 'DISPONIBLE'
);

-- Table des réservations
CREATE TABLE reservation (
    id INT AUTO_INCREMENT PRIMARY KEY,
    client_id INT NOT NULL,
    chambre_id INT NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE NOT NULL,
    statut ENUM('EN_ATTENTE','CONFIRMEE','ANNULEE')
        DEFAULT 'EN_ATTENTE',
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (client_id) REFERENCES client(id),
    FOREIGN KEY (chambre_id) REFERENCES chambre(id),

    CHECK (date_fin > date_debut)
);

USE gestion_hotel;

-- Utilisateurs de démonstration
INSERT INTO utilisateur
(nom,email,mot_de_passe,role) VALUES
('Admin','admin@gmail.com','admin123','ADMIN'),
('Utilisateur','user@gmail.com','user123','USER');

-- 10 clients
INSERT INTO client (nom,prenom,telephone,email) VALUES
('Alami','Ahmed','0611111111','ahmed@gmail.com'),
('Benali','Sara','0622222222','sara@gmail.com'),
('Idrissi','Youssef','0633333333','youssef@gmail.com'),
('Amrani','Salma','0644444444','salma@gmail.com'),
('Fassi','Omar','0655555555','omar@gmail.com'),
('Karimi','Nadia','0666666666','nadia@gmail.com'),
('Tazi','Hamza','0677777777','hamza@gmail.com'),
('Alaoui','Imane','0688888888','imane@gmail.com'),
('Bennani','Anas','0699999999','anas@gmail.com'),
('Saidi','Meryem','0600000000','meryem@gmail.com');

-- 10 chambres
INSERT INTO chambre
(numero,type,prix,capacite,statut) VALUES
('101','Simple',200,1,'DISPONIBLE'),
('102','Double',350,2,'DISPONIBLE'),
('103','Suite',700,4,'DISPONIBLE'),
('104','Simple',220,1,'DISPONIBLE'),
('105','Double',400,2,'DISPONIBLE'),
('106','Suite',800,4,'DISPONIBLE'),
('107','Simple',250,1,'DISPONIBLE'),
('108','Double',450,2,'DISPONIBLE'),
('109','Suite',900,4,'DISPONIBLE'),
('110','Double',380,2,'MAINTENANCE');

-- 10 réservations d'essai
INSERT INTO reservation
(client_id,chambre_id,date_debut,date_fin,statut) VALUES
(1,1,'2027-01-01','2027-01-03','CONFIRMEE'),
(2,2,'2027-01-02','2027-01-05','CONFIRMEE'),
(3,3,'2027-01-04','2027-01-06','EN_ATTENTE'),
(4,4,'2027-01-07','2027-01-09','CONFIRMEE'),
(5,5,'2027-01-10','2027-01-12','CONFIRMEE'),
(6,6,'2027-01-13','2027-01-15','EN_ATTENTE'),
(7,7,'2027-01-16','2027-01-18','CONFIRMEE'),
(8,8,'2027-01-19','2027-01-21','CONFIRMEE'),
(9,9,'2027-01-22','2027-01-24','EN_ATTENTE'),
(10,10,'2027-01-25','2027-01-27','CONFIRMEE');

USE gestion_hotel;

SELECT * FROM utilisateur;
SELECT * FROM client;
SELECT * FROM chambre;
SELECT * FROM reservation;