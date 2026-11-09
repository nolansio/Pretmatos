INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Micro cravate Sennheiser', 'MIC-001', 'AUDIO', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Micro main Shure SM58', 'MIC-002', 'AUDIO', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Caméra Sony ZV-E10', 'CAM-001', 'VIDEO', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Trépied vidéo Manfrotto', 'TRE-001', 'VIDEO', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Vidéoprojecteur Epson EB-W49', 'VP-001', 'PROJECTION', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Moniteur d''appoint Dell 24 pouces', 'ECR-001', 'INFORMATIQUE', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Hub USB-C Anker', 'INF-001', 'INFORMATIQUE', true);
INSERT INTO Materiel(nom, numero_inventaire, categorie, actif) VALUES ('Vidéoprojecteur Acer (réformé)', 'VP-001', 'PROJECTION', false);

INSERT INTO Emprunt(materiel_id, emprunteur, date_emprunt, date_retour_prevue, date_retour) VALUES (3, 'Karim Benali', CURRENT_DATE - INTERVAL '3' DAY, CURRENT_DATE + INTERVAL '4' DAY, null);
INSERT INTO Emprunt(materiel_id, emprunteur, date_emprunt, date_retour_prevue, date_retour) VALUES (5, 'Léa Fabre', CURRENT_DATE - INTERVAL '1' DAY, CURRENT_DATE + INTERVAL '1' DAY, null);
INSERT INTO Emprunt(materiel_id, emprunteur, date_emprunt, date_retour_prevue, date_retour) VALUES (1, 'Sophie Martin', CURRENT_DATE - INTERVAL '20' DAY, CURRENT_DATE - INTERVAL '15' DAY, CURRENT_DATE - INTERVAL '14' DAY);
