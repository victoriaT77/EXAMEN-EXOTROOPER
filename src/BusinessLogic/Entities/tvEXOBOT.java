package BusinessLogic.Entities;

import BusinessLogic.Interfaces.tvIIAEXO;
import Infrastucture.tvCMD;

import java.util.Random;

public abstract class tvEXOBOT implements tvIIAEXO {
    
    protected int tvIdExobot;
    protected String tvTipoExobot;
    protected boolean tvEntrenado;
    protected int tvNroAccion;
    protected int tvBateria;

    private String[] tvListaExpertos = {
        "Dr. House", 
        "Capitán Price", 
        "Sargento Ripley", 
        "Medico Strange"
    };

    public tvEXOBOT(int id, String tipo) {
        this.tvIdExobot = id;
        this.tvTipoExobot = tipo;
        this.tvEntrenado = false;
        this.tvNroAccion = 0;
        this.tvBateria = 100;
    }

    @Override
    public boolean tvEntrenar() {
        try {
            this.tvEntrenado = true;

            Random tvRand = new Random();
            String tvExperto = tvListaExpertos[tvRand.nextInt(tvListaExpertos.length)];

            String tvArma = "ArmaGenerica";
            String tvAccion = "accion";

            if (this.tvTipoExobot.equalsIgnoreCase("ExoMedico")) { 
                tvArma = "BioSensor"; 
                tvAccion = "asistir"; 
            } else if (this.tvTipoExobot.equalsIgnoreCase("ExoAsalto")) { 
                tvArma = "Fusil"; 
                tvAccion = "disparar"; 
            } else if (this.tvTipoExobot.equalsIgnoreCase("ExoInfanteria")) {
                tvArma = "Misil";
                tvAccion = "disparar";
            }

            String tvMensajeLog = String.format("%s %s %s", tvExperto, tvArma, tvAccion);

            tvCMD.tvWriteLog(tvMensajeLog, "GOOD");
            
            return true;

        } catch (Exception e) {
            tvCMD.tvWriteLog("Error durante el entrenamiento: " + e.getMessage(), "ERROR");
            return false;
        }
    }
    
    public abstract void tvUsarEspecialidad(); 

    public int tvGetId() { return tvIdExobot; }
    public String tvGetTipo() { return tvTipoExobot; }
    public String tvGetEntrenado() { return tvEntrenado ? "SI" : "NO"; }
    public int tvGetNroAccion() { return tvNroAccion; }
}