CREATE TABLE tvSoldado (
    tvCedula VARCHAR(20) PRIMARY KEY NOT NULL, 
    tvNombreCompleto VARCHAR(100) NOT NULL,
    tvClave VARCHAR(50) NOT NULL
);

CREATE TABLE tvCatalogoArma (
    tvTipoExobotRef VARCHAR(50) PRIMARY KEY NOT NULL,
    tvNombreArma VARCHAR(50) NOT NULL,
    tvTipoMunicion VARCHAR(50) NOT NULL,
    tvAccionAsociada VARCHAR(50) NOT NULL
);

CREATE TABLE tvExobot (
    tvIdExobot INTEGER PRIMARY KEY AUTOINCREMENT, 
    tvTipoExobot VARCHAR(50) NOT NULL,
    tvEntrenado VARCHAR(2) DEFAULT 'NO',
    tvNroAccion INTEGER DEFAULT 0,
    tvBateria INTEGER DEFAULT 100,
    tvCedulaSoldado VARCHAR(20),
    FOREIGN KEY(tvCedulaSoldado) REFERENCES tvSoldado(tvCedula),
    FOREIGN KEY(tvTipoExobot) REFERENCES tvCatalogoArma(tvTipoExobotRef)
);

CREATE TABLE tvBitacora (
    tvIdLog INTEGER PRIMARY KEY AUTOINCREMENT,
    tvFechaHora DATETIME DEFAULT CURRENT_TIMESTAMP,
    tvTipoEvento VARCHAR(10),
    tvMensaje TEXT,
    tvIdExobot INTEGER,
    FOREIGN KEY(tvIdExobot) REFERENCES tvExobot(tvIdExobot)
);

INSERT INTO tvSoldado (tvCedula, tvNombreCompleto, tvClave) VALUES ('patmic', 'Patricio Michael Paccha', '123');
INSERT INTO tvSoldado (tvCedula, tvNombreCompleto, tvClave) VALUES ('0850426867', 'Victoria Jureisy Torres Quiñonez', '123');

INSERT INTO tvCatalogoArma VALUES ('ExoAsalto', 'Fusil', 'Municion', 'disparar');
INSERT INTO tvCatalogoArma VALUES ('ExoExplorador', 'GPS', 'Energia', 'detectar');
INSERT INTO tvCatalogoArma VALUES ('ExoInfanteria', 'Misil', 'Municion', 'disparar');
INSERT INTO tvCatalogoArma VALUES ('ExoMedico', 'BioSensor', 'Energia', 'asistir');
INSERT INTO tvCatalogoArma VALUES ('ExoComando', 'Laser', 'Municion', 'disparar');