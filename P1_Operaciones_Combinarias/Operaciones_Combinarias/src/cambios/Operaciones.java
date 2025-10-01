package cambios;

/**Clase abstracta Operaciones**/
public abstract class Operaciones {
    /**Atributos privados**/
    private double montoACambiar;
    private double montoCambiado;

    // Constructor
    public Operaciones(double montoACambiar) {
        this.montoACambiar = montoACambiar;
    }

    /**Metodos Setter y Getter de montoACambiar y montoCambiado**/
    public void setMontoACambiar(double montoACambiar) {
        this.montoACambiar = montoACambiar;
    } 
    public void setMontoCambiado(double montoCambiado) {
        this.montoCambiado = montoCambiado;
    }
    public double getMontoACambiar() {
        return montoACambiar;
    }
    public double getMontoCambiado() {
        return montoCambiado;
    }

    
    
    /**Metodo abstracto para Calcular_Cambio**/
    public abstract void calcular_cambio();
}
