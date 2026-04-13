-- Tabulka uživatelů
CREATE TABLE uzivatele (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           email VARCHAR(100) NOT NULL UNIQUE,
                           heslo VARCHAR(255) NOT NULL
);

-- Tabulka podniků
CREATE TABLE podniky (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         nazev VARCHAR(100) NOT NULL,
                         popis VARCHAR(255),
                         url_fotografie VARCHAR(255)
);

-- Tabulka hodnocení
CREATE TABLE hodnoceni (
                           id INT AUTO_INCREMENT PRIMARY KEY,
                           uzivatel_id INT NOT NULL,
                           podnik_id INT NOT NULL,
                           hodnota INT NOT NULL CHECK (hodnota BETWEEN 1 AND 5),
                           komentar TEXT,
                           UNIQUE (uzivatel_id, podnik_id),
                           FOREIGN KEY (uzivatel_id) REFERENCES uzivatele(id) ON DELETE CASCADE,
                           FOREIGN KEY (podnik_id) REFERENCES podniky(id) ON DELETE CASCADE
);

INSERT INTO podniky (nazev, popis, url_fotografie) VALUES
('Barber King', 'Moderní barber shop v centru města.', '/fotografie/1.png'),
('Pizza House', 'Nejlepší pizza široko daleko.', '/fotografie/2.png'),
('Fitness Zone', 'Moderní fitness centrum s kvalitním vybavením.', '/fotografie/3.png'),
('Cafe Relax', 'Příjemná kavárna s výběrovou kávou.', '/fotografie/4.png'),
('Auto Moto Servis', 'Profesionální servis pro vaše vozidla.', '/fotografie/5.png'),
('Beauty Studio', 'Kosmetické služby na vysoké úrovni.', '/fotografie/6.png'),
('IT Solutions', 'Vývoj webových aplikací a IT služby.', '/fotografie/7.png'),
('Burger Point', 'Šťavnaté burgery z kvalitních surovin.', '/fotografie/8.png');

INSERT INTO hodnoceni (uzivatel_id, podnik_id, hodnota, komentar) VALUES
-- 1 Barber King
(1, 1, 5, 'Skvělý střih a přístup!'),
(2, 1, 5, 'Velmi dobré, ale čekal jsem kratší čekání.'),

-- 2 Pizza House
(1, 2, 5, 'Nejlepší pizza co jsem měl!'),
(2, 2, 4, 'Výborné, ale mohl by být větší výběr.'),

-- 3 Fitness Zone
(1, 3, 3, 'Super vybavení a prostředí.'),
(2, 3, 5, 'Top gym, chodím pravidelně.'),

-- 4 Cafe Relax
(1, 4, 4, 'Perfektní káva a atmosféra.'),
(2, 4, 3, 'Příjemné místo na práci.'),

-- 5 Auto Moto Servis
(1, 5, 3, 'Rychlá oprava, spokojenost.'),
(2, 5, 2, 'Profesionální přístup.'),

-- 6 Beauty Studio
(1, 6, 1, 'Skvělá péče, doporučuji.'),
(2, 6, 5, 'Hezké prostředí a služby.'),

-- 7 IT Solutions
(1, 7, 5, 'Výborná spolupráce na projektu.'),
(2, 7, 2, 'Kvalitní práce, menší zpoždění.'),

-- 8 Burger Point
(1, 8, 5, 'Luxusní burgery!'),
(2, 8, 4, 'Chuť super, ale menší porce.');