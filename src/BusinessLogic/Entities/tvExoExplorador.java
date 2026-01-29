package BusinessLogic.Entities;

public class tvExoExplorador extends tvEXOBOT {

    public tvExoExplorador(int id) {
        super(id, "ExoExplorador");
    }

    @Override
    public boolean tvAccionArma(String tvMunicion) {
        this.tvNroAccion++;
        
        System.out.println("ExoExplorador realizando reconocimiento con " + tvMunicion);
        return true;
    }

    @Override
    public void tvUsarEspecialidad() {
        System.out.println("Activando modo sigiloso (ExoExplorador)...");
    }
    
}
