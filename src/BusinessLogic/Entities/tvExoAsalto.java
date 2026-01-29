package BusinessLogic.Entities;

import Infrastucture.tvCMD;

public class tvExoAsalto extends tvEXOBOT {

    public tvExoAsalto(int id) {
        super(id, "ExoAsalto");
    }

    @Override
    public boolean tvAccionArma(String tvMunicion) {
        this.tvNroAccion++;
        
        tvCMD.tvWriteLog("ExoAsalto disparando con " + tvMunicion, "GOOD");
        return true;
    }

    @Override
    public void tvUsarEspecialidad() {
        System.out.println("Activando modo de asalto (ExoAsalto)...");
    }
    
}
