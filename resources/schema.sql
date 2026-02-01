DROP TABLE IF EXISTS quests;
DROP TABLE IF EXISTS characters;
DROP TABLE IF EXISTS worlds;

CREATE TABLE worlds (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(100) UNIQUE NOT NULL,
                        universe_type VARCHAR(50) NOT NULL
);

CREATE TABLE characters (
                            id SERIAL PRIMARY KEY,
                            name VARCHAR(100) UNIQUE NOT NULL,
                            power_level INT NOT NULL,
                            type VARCHAR(20) NOT NULL,
                            world_id INT NOT NULL,
                            FOREIGN KEY (world_id) REFERENCES worlds(id)
);

CREATE TABLE quests (
                        id SERIAL PRIMARY KEY,
                        title VARCHAR(120) UNIQUE NOT NULL,
                        required_power INT NOT NULL,
                        access_type VARCHAR(20) NOT NULL,
                        world_id INT NOT NULL,
                        FOREIGN KEY (world_id) REFERENCES worlds(id)
);

INSERT INTO worlds(name, universe_type) VALUES
                                            ('Land of Ooo', 'Canon'),
                                            ('Fionna World', 'Multiverse');