-- =============================================================
-- SCRIPT FINAL - Base de données dobo_db
-- Fiompiana Trondro (Gestion de Pisciculture)
-- =============================================================
-- Ce script crée la base et toutes les tables nécessaires.
-- À exécuter sur un MySQL propre (ou après avoir DROP la base).
-- =============================================================

CREATE DATABASE IF NOT EXISTS poisson;
USE poisson;

-- =============================================================
-- 1. TABLE Race
--    Représente une race de poisson avec ses caractéristiques
-- =============================================================
CREATE TABLE Race (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(255),
    prixAchat REAL,
    prixVente REAL,
    poidsMax REAL,
    CapaciteAugmentation REAL
);

-- =============================================================
-- 2. TABLE Poisson
--    Un poisson individuel, lié à une race
--    - poidsDepart   : poids à l'insertion
--    - poidsActuel   : dernier poids connu
--    - estRassasie   : si le poisson est rassasié
--    - estDeplace    : si le poisson a déjà été déplacé (anti-boucle)
-- =============================================================
CREATE TABLE Poisson (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    nom TEXT NOT NULL,
    raceId INTEGER,
    poidsDepart REAL DEFAULT NULL,
    poidsActuel REAL,
    estRassasie BOOLEAN DEFAULT FALSE,
    estDeplace BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (raceId) REFERENCES Race(id)
);

-- =============================================================
-- 3. TABLE nutriments
--    Types de nutriments dynamiques (protéines, glucides, etc.)
-- =============================================================
CREATE TABLE nutriments (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    nutrimentNom TEXT NOT NULL
);

-- =============================================================
-- 4. TABLE raceNutriments
--    Besoin en nutriments par race (en grammes)
-- =============================================================
CREATE TABLE raceNutriments (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    raceId INTEGER,
    nutrimentId INTEGER,
    quantite REAL NOT NULL,
    FOREIGN KEY (raceId) REFERENCES Race(id),
    FOREIGN KEY (nutrimentId) REFERENCES nutriments(id)
);

-- =============================================================
-- 5. TABLE Aliment
--    Un aliment avec son prix par kilo
-- =============================================================
CREATE TABLE Aliment (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    nom TEXT NOT NULL,
    prixParKilo REAL NOT NULL
);

-- =============================================================
-- 6. TABLE alimentNutriments
--    Taux de nutriments par aliment (en %)
-- =============================================================
CREATE TABLE alimentNutriments (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    alimentId INTEGER,
    nutrimentId INTEGER,
    taux REAL NOT NULL,
    FOREIGN KEY (alimentId) REFERENCES Aliment(id),
    FOREIGN KEY (nutrimentId) REFERENCES nutriments(id)
);

-- =============================================================
-- 7. TABLE Sakafo
--    Un plat = un aliment + une quantité (en grammes)
-- =============================================================
CREATE TABLE Sakafo (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    alimentId INTEGER,
    quantite REAL NOT NULL,
    FOREIGN KEY (alimentId) REFERENCES Aliment(id)
);

-- =============================================================
-- 8. TABLE Dobo
--    Un bassin / étang pour les poissons
--    - tailleMax : nombre max de poissons (défaut 15)
-- =============================================================
CREATE TABLE Dobo (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    nomDobo VARCHAR(255) NOT NULL,
    tailleMax INTEGER DEFAULT 15
);

-- =============================================================
-- 9. TABLE Dobo_Poisson
--    Lien entre un bassin et ses poissons (date d'ajout)
-- =============================================================
CREATE TABLE Dobo_Poisson (
    Dobo_Poisson_id INTEGER PRIMARY KEY AUTO_INCREMENT,
    doboId INTEGER,
    poissonId INTEGER,
    dateAjout DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (doboId) REFERENCES Dobo(id),
    FOREIGN KEY (poissonId) REFERENCES Poisson(id)
);

-- =============================================================
-- 10. TABLE Dobo_Sakafo
--     Historique des nourrissages
--     - poidsavantpoisson : poids du poisson avant le repas
--     - poidspoisson      : poids du poisson après le repas
--     - poidsActuel       : poids actuel (redondant, pour requêtes rapides)
-- =============================================================
CREATE TABLE Dobo_Sakafo (
    dobo_sakafo_id INTEGER PRIMARY KEY AUTO_INCREMENT,
    doboId INTEGER,
    sakafoId INTEGER,
    poissonId INTEGER,
    poidsavantpoisson REAL,
    poidspoisson REAL,
    poidsActuel REAL,
    dateNourrissage DATETIME,
    FOREIGN KEY (doboId) REFERENCES Dobo(id),
    FOREIGN KEY (sakafoId) REFERENCES Sakafo(id)
);

-- =============================================================
-- 11. TABLE Seuil
--     Seuil de poids global pour le déplacement des poissons
--     (un seul enregistrement, s'applique à tous les poissons)
-- =============================================================
CREATE TABLE Seuil (
    id INTEGER PRIMARY KEY AUTO_INCREMENT,
    poidsSeuil REAL NOT NULL,
    description VARCHAR(255)
);

-- Seuil par défaut : 500 grammes
INSERT INTO Seuil (poidsSeuil, description) 
VALUES (500, 'Seuil de poids pour déplacement automatique');


-- =============================================================
-- SCRIPT DE VIDANGE (à exécuter pour vider toutes les données)
-- Décommenter les lignes ci-dessous si besoin
-- =============================================================
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE Dobo_Sakafo;
TRUNCATE TABLE Dobo_Poisson;
TRUNCATE TABLE Sakafo;
TRUNCATE TABLE alimentNutriments;
TRUNCATE TABLE raceNutriments;
TRUNCATE TABLE Aliment;
TRUNCATE TABLE nutriments;
TRUNCATE TABLE Poisson;
TRUNCATE TABLE Dobo;
TRUNCATE TABLE Race;
TRUNCATE TABLE Seuil;
SET FOREIGN_KEY_CHECKS = 1;
