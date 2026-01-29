package BusinessLogic.Entities;

public class tvExoComando extends tvEXOBOT {

    public tvExoComando(int id) {
        super(id, "ExoComando");
    }

    @Override
    public boolean tvAccionArma(String tvMunicion) {
        this.tvNroAccion++;
        
        System.out.println("ExoComando ejecutando acción táctica con " + tvMunicion);
        return true;
    }

    @Override
    public void tvUsarEspecialidad() {
        System.out.println("Activando modo comando (ExoComando)...");
    }
    
}
