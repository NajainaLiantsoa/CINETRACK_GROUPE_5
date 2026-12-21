
-- ==========================================
-- DATABASE: CINETRACK2
-- ==========================================

-- 1. Table Film
CREATE TABLE Film (
    id_film SERIAL PRIMARY KEY,
    titre_film VARCHAR(100) NOT NULL,
    genre_film VARCHAR(50) NOT NULL,
    duree_film INT NOT NULL,
    synopsis_film TEXT,
    date_sortie DATE NOT NULL,
    age_minimum INT NOT NULL,
    langue VARCHAR(50) NOT NULL,
    is_delete BOOLEAN DEFAULT FALSE
);

-- 2. Table Salle
CREATE TABLE Salle (
    id_salle SERIAL PRIMARY KEY,
    nom_salle VARCHAR(50) NOT NULL UNIQUE,
    capacite_salle INT NOT NULL,
    statut_salle BOOLEAN NOT NULL DEFAULT TRUE,
    is_delete BOOLEAN DEFAULT FALSE
);

-- 3. Table Seance
CREATE TABLE Seance (
    id_seance SERIAL PRIMARY KEY,
    id_film INT NOT NULL,
    id_salle INT NOT NULL,
    date_heure_debut TIMESTAMP NOT NULL,
    is_delete BOOLEAN DEFAULT FALSE,

    -- Relations avec Film et Salle
    FOREIGN KEY (id_film) REFERENCES Film(id_film),
    FOREIGN KEY (id_salle) REFERENCES Salle(id_salle),

    -- Une salle ne peut pas avoir deux seances au meme moment
    UNIQUE (id_salle, date_heure_debut)
);

-- 4. Table Utilisateur
CREATE TABLE Utilisateur (
    id_utilisateur SERIAL PRIMARY KEY,
    nom_utilisateur VARCHAR(100) NOT NULL,
    email_utilisateur VARCHAR(100) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    role_utilisateur VARCHAR(50) NOT NULL,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    statut_utilisateur BOOLEAN DEFAULT FALSE,
    is_delete BOOLEAN DEFAULT FALSE
);

-- 5. Table Client
CREATE TABLE Client (
    id_client SERIAL PRIMARY KEY,
    nom_client VARCHAR(100) NOT NULL,
    email_client VARCHAR(100),
    telephone_client VARCHAR(20) NOT NULL UNIQUE,
    date_creation_client DATE NOT NULL DEFAULT CURRENT_DATE,
    is_delete BOOLEAN DEFAULT FALSE
);

-- 6. Table Avis
CREATE TABLE Avis (
    id_avis SERIAL PRIMARY KEY,
    id_client INT NOT NULL,
    id_film INT NOT NULL,
    note INT NOT NULL CHECK (note BETWEEN 1 AND 5),
    commentaire TEXT DEFAULT 'NONE',
    date_avis TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    is_delete BOOLEAN DEFAULT FALSE,

    -- Relations avec Client et Film
    FOREIGN KEY (id_client) REFERENCES Client(id_client),
    FOREIGN KEY (id_film) REFERENCES Film(id_film),

    -- Un client ne peut donner qu'un avis par film
    UNIQUE (id_client, id_film)
);

-- 7. Table Tarif
CREATE TABLE Tarif (
    id_tarif SERIAL PRIMARY KEY,
    nom_tarif VARCHAR(50) NOT NULL UNIQUE,
    description_tarif TEXT,
    prix_tarif DECIMAL(10,2) NOT NULL CHECK (prix_tarif >= 0),
    statut_tarif BOOLEAN DEFAULT TRUE,
    is_delete BOOLEAN DEFAULT FALSE
);

-- 8. Table Reservation
CREATE TABLE Reservation (
    id_reservation SERIAL PRIMARY KEY,
    numero_billet VARCHAR(50) NOT NULL UNIQUE,
    id_client INT NOT NULL,
    id_seance INT NOT NULL,
    id_utilisateur INT NOT NULL,
    id_tarif INT NOT NULL,
    nom_place VARCHAR(20) NOT NULL,
    date_reservation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    statut_reservation VARCHAR(50) NOT NULL,
    is_delete BOOLEAN DEFAULT FALSE,

    -- Relations avec les autres tables
    FOREIGN KEY (id_client) REFERENCES Client(id_client),
    FOREIGN KEY (id_seance) REFERENCES Seance(id_seance),
    FOREIGN KEY (id_utilisateur) REFERENCES Utilisateur(id_utilisateur),
    FOREIGN KEY (id_tarif) REFERENCES Tarif(id_tarif),

    -- Une place ne peut etre reservee qu'une fois par seance
    UNIQUE (id_seance, nom_place)
);