package BusinessLogic.Entities;

import Infrastucture.tvCMD;

public class tvExoMedico extends tvEXOBOT {

    public tvExoMedico(int id) {
        super(id, "ExoMedico");
    }

    @Override
    public boolean tvAccionArma(String tvMunicion) {
        this.tvNroAccion++;
        
        tvCMD.tvWriteLog("ExoMedico activando BioSensor con " + tvMunicion, "GOOD");
        return true;
    }

    @Override
    public void tvUsarEspecialidad() {
        System.out.println("Desplegando campo de regeneración (ExoMedico)...");
    }
}