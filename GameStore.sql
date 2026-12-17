CREATE DATABASE GameStore;
GO

USE GameStore;
GO

CREATE TABLE games (
    id INT IDENTITY(1,1) PRIMARY KEY,
    title NVARCHAR(100) NOT NULL,
    genre NVARCHAR(50) NOT NULL,
    platform NVARCHAR(50) NOT NULL,
    price DECIMAL(10,2) NOT NULL,
    quantity INT NOT NULL
);
USE GameStore;
GO

INSERT INTO games (title, genre, platform, price, quantity)
VALUES
('Cyberpunk 2077', 'RPG', 'PC', 119.99, 12),
('Counter-Strike 2', 'FPS', 'PC', 0.00, 50),
('The Witcher 3: Wild Hunt', 'RPG', 'PC', 59.99, 15),
('Genshin Impact', 'Action RPG', 'PC', 0.00, 30),
('osu!', 'Rhythm', 'PC', 0.00, 25),
('F1 25', 'Racing', 'PC', 139.99, 10),
('Metal Gear Solid Delta: Snake Eater', 'Stealth', 'PS5', 139.99, 8),
('Forza Horizon 6', 'Racing', 'Xbox', 139.99, 15),
('Baldur''s Gate 3', 'RPG', 'PC', 119.99, 12),
('Persona 5 Royal', 'JRPG', 'PC', 119.99, 7),
('Uncharted 4: A Thief''s End', 'Action-Adventure', 'PS4', 39.99, 9),
('Hearts of Iron IV', 'Strategy', 'PC', 79.99, 14),
('Battlefield 6', 'FPS', 'PC', 139.99, 20),
('Resident Evil 4 Remake', 'Survival Horror', 'PC', 79.99, 11),
('Resident Evil 4 (2005)', 'Survival Horror', 'PC', 19.99, 6),
('Resident Evil 2', 'Survival Horror', 'PC', 59.99, 10),
('Dispatch', 'Adventure', 'PC', 59.99, 8),
('S.T.A.L.K.E.R. 2: Heart of Chornobyl', 'FPS', 'PC', 119.99, 13),
('Zenless Zone Zero', 'Action RPG', 'PC', 0.00, 35),
('Arma Reforger', 'Military Simulation', 'PC', 79.99, 9),
('Apex Legends', 'Battle Royale', 'PC', 0.00, 40),
('Assetto Corsa', 'Racing Simulation', 'PC', 39.99, 16);

SELECT * FROM games;