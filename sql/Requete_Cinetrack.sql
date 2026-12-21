
-- ==========================================
-- DONNEES DE TEST : CINETRACK2
-- 3 exemples par table
-- ==========================================

-- 1. TABLE FILM
INSERT INTO Film (
    titre_film, genre_film, duree_film,
    synopsis_film, date_sortie, age_minimum,
    langue, is_delete
)
VALUES
    ('Avatar', 'Science-fiction', 162,
     'Un monde extraordinaire', '2009-12-16', 13, 'Anglais', FALSE),

    ('Titanic', 'Romance', 195,
     'Une histoire damour', '1997-12-19', 12, 'Anglais', FALSE),

    ('The Lion King', 'Animation', 88,
     'Un jeune lion devient roi', '1994-06-24', 0, 'Anglais', FALSE);


-- 2. TABLE SALLE
INSERT INTO Salle (
    nom_salle, capacite_salle, statut_salle, is_delete
)
VALUES
    ('Salle Voltaire', 55, TRUE, FALSE),
    ('Salle Pythagore', 45, TRUE, FALSE),
    ('Salle Descartes', 50, TRUE, FALSE);


-- 3. TABLE SEANCE
INSERT INTO Seance (
    id_film, id_salle, date_heure_debut, is_delete
)
VALUES
    (1, 1, '2026-12-15 10:00:00', FALSE),
    (2, 2, '2026-12-15 14:00:00', FALSE),
    (3, 3, '2026-12-15 18:00:00', FALSE);


-- 4. TABLE UTILISATEUR
INSERT INTO Utilisateur (
    nom_utilisateur, email_utilisateur,
    mot_de_passe, role_utilisateur,
    statut_utilisateur, is_delete
)
VALUES
    ('Admin', 'admin@cinetrack.com',
     'admin123', 'Administrateur', TRUE, FALSE),

    ('Jean', 'jean@cinetrack.com',
     'jean123', 'Employe', TRUE, FALSE),

    ('Marie', 'marie@cinetrack.com',
     'marie123', 'Employe', FALSE, FALSE);


-- 5. TABLE CLIENT
INSERT INTO Client (
    nom_client, email_client,
    telephone_client, is_delete
)
VALUES
    ('Jean Dupont', 'jean@gmail.com', '57123456', FALSE),
    ('Marie Paul', 'marie@gmail.com', '58234567', FALSE),
    ('Kevin Smith', 'kevin@gmail.com', '59345678', FALSE);


-- 6. TABLE AVIS
INSERT INTO Avis (
    id_client, id_film, note,
    commentaire, is_delete
)
VALUES
    (1, 1, 5, 'Excellent film', FALSE),
    (2, 2, 4, 'Tres belle histoire', FALSE),
    (3, 3, 5, 'Film magnifique', FALSE);


-- 7. TABLE TARIF
INSERT INTO Tarif (
    nom_tarif, description_tarif,
    prix_tarif, statut_tarif, is_delete
)
VALUES
    ('Standard', 'Tarif normal', 250.00, TRUE, FALSE),
    ('Etudiant', 'Tarif pour les etudiants', 180.00, TRUE, FALSE),
    ('VIP', 'Tarif salle VIP', 500.00, TRUE, FALSE);


-- 8. TABLE RESERVATION
INSERT INTO Reservation (
    numero_billet, id_client, id_seance,
    id_utilisateur, id_tarif, nom_place,
    statut_reservation, is_delete
)
VALUES
    ('BIL001', 1, 1, 1, 1, 'A1', 'Confirmee', FALSE),
    ('BIL002', 2, 2, 2, 2, 'A1', 'Confirmee', FALSE),
    ('BIL003', 3, 3, 1, 3, 'B1', 'En attente', FALSE);


-- ==========================================
-- VERIFICATION DES DONNEES
-- ==========================================

SELECT * FROM Film;
SELECT * FROM Salle;
SELECT * FROM Seance;
SELECT * FROM Utilisateur;
SELECT * FROM Client;
SELECT * FROM Avis;
SELECT * FROM Tarif;
SELECT * FROM Reservation;


-- ==========================================
-- VERIFICATION DES RESERVATIONS
-- ==========================================

SELECT
    r.numero_billet,
    c.nom_client,
    f.titre_film,
    s.date_heure_debut,
    sa.nom_salle,
    r.nom_place,
    t.nom_tarif,
    t.prix_tarif,
    r.statut_reservation
FROM Reservation r
         JOIN Client c ON r.id_client = c.id_client
         JOIN Seance s ON r.id_seance = s.id_seance
         JOIN Film f ON s.id_film = f.id_film
         JOIN Salle sa ON s.id_salle = sa.id_salle
         JOIN Tarif t ON r.id_tarif = t.id_tarif
WHERE r.is_delete = FALSE;
