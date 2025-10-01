package cambios;
import data.DatosClientes;

/**Clase Compra extiende de Operaciones**/
public class Compra extends Operaciones {
    //Constructor de Compra
    public Compra(double montoACambiar) {
        super(montoACambiar);
    }
    /**Sobreescritura de Metodo Calcular_Cambio**/
    @Override
    public void calcular_cambio() {
       
        //Set y Get para acceder a los montos de atributos privados
        setMontoCambiado(getMontoACambiar() * DatosClientes.tasaCompra);
    }
}