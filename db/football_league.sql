--create db

CREATE DATABASE IF NOT EXISTS football_league_db;
USE football_league_db;

--create tables

CREATE TABLE Team (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    country VARCHAR(50) NOT NULL
);

CREATE TABLE Player (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    team_id INT,
    FOREIGN KEY (team_id) REFERENCES Team(id)
);

CREATE TABLE Stats (
    player_id INT PRIMARY KEY,
    goals INT DEFAULT 0,
    assists INT DEFAULT 0,
    tackles INT DEFAULT 0,
    FOREIGN KEY (player_id) REFERENCES Player(id)
);

--insert data

INSERT INTO Team (name, country) VALUES 
('Barcelona', 'Spain'),
('Manchester United', 'UK'),
('Juventus', 'Italy');

INSERT INTO Player (name, team_id) VALUES 
('Lionel Messi', 1),
('Cristiano Ronaldo', 3),
('Bruno Fernandes', 2);

INSERT INTO Stats (player_id, goals, assists, tackles) VALUES
(1, 30, 12, 4),
(2, 28, 9, 6),
(3, 20, 15, 5);
