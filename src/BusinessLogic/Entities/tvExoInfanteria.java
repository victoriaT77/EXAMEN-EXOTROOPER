package BusinessLogic.Entities;

import Infrastucture.tvCMD;

public class tvExoInfanteria extends tvEXOBOT {

    public tvExoInfanteria(int id) {
        super(id, "ExoInfanteria");
    }

    @Override
    public boolean tvAccionArma(String tvMunicion) {
        this.tvNroAccion++;
        
        tvCMD.tvWriteLog("ExoInfanteria lanzando misil con " + tvMunicion, "GOOD");
        return true;
    }

    @Override
    public void tvUsarEspecialidad() {
        System.out.println("Activando modo de defensa (ExoInfanteria)...");
    }
    
}
