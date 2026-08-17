INSERT INTO nutriments (nutrimentNom) VALUES ('Proteine');
INSERT INTO nutriments (nutrimentNom) VALUES ('Glucide');
INSERT INTO nutriments (nutrimentNom) VALUES ('Calcium');

-- 2. Race: Tilapia
-- User specs: PA 100, PV 1200, 10g augmentation, needs (2, 3, 4)
INSERT INTO Race (nom, prixAchat, prixVente, poidsMax, CapaciteAugmentation) 
VALUES ('Tilapia', 100, 1200, 1000, 10);

-- Needs for Tilapia (Race 1)
INSERT INTO raceNutriments (raceId, nutrimentId, quantite) VALUES (1, 1, 2);
INSERT INTO raceNutriments (raceId, nutrimentId, quantite) VALUES (1, 2, 3);
INSERT INTO raceNutriments (raceId, nutrimentId, quantite) VALUES (1, 3, 4);

-- 3. Aliment: Carotte
-- User specs: Proteine 10%, Glucide 10%, Calcium 10%
INSERT INTO Aliment (nom, prixParKilo) VALUES ('Carotte', 500);

-- Taux for Carotte (Aliment 1)
INSERT INTO alimentNutriments (alimentId, nutrimentId, taux) VALUES (1, 1, 10);
INSERT INTO alimentNutriments (alimentId, nutrimentId, taux) VALUES (1, 2, 10);
INSERT INTO alimentNutriments (alimentId, nutrimentId, taux) VALUES (1, 3, 10);

-- 4. Sakafo: 1000g of Carotte
INSERT INTO Sakafo (alimentId, quantite) VALUES (1, 1000);

-- 5. Dobos
INSERT INTO Dobo (nomDobo) VALUES ('Dobo 1');

-- 6. Poissons (Race 1: Tilapia)
INSERT INTO Poisson (nom, raceId, poidsDepart, poidsActuel) VALUES ('A', 1, 300, 300);
INSERT INTO Poisson (nom, raceId, poidsDepart, poidsActuel) VALUES ('B', 1, 100, 100);
INSERT INTO Poisson (nom, raceId, poidsDepart, poidsActuel) VALUES ('C', 1, 100, 100);
INSERT INTO Poisson (nom, raceId, poidsDepart, poidsActuel) VALUES ('D', 1, 100, 100);

-- 7. Link Poissons to Dobos
INSERT INTO Dobo_Poisson (doboId, poissonId) VALUES (1, 1);
INSERT INTO Dobo_Poisson (doboId, poissonId) VALUES (1, 2);
INSERT INTO Dobo_Poisson (doboId, poissonId) VALUES (1, 3);
INSERT INTO Dobo_Poisson (doboId, poissonId) VALUES (1, 4);

-- 8. Seuil (Threshold for movement)
-- Insert or update the threshold value (e.g., 700g)
INSERT INTO Seuil (id, poidsSeuil, description) 
VALUES (1, 400, 'Seuil de poids pour déplacement automatique')
ON DUPLICATE KEY UPDATE poidsSeuil = 400;