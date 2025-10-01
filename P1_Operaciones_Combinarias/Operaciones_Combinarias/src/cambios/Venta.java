package cambios;
import data.DatosClientes;


/**Clase Compra extiende de Operaciones**/
public class Venta extends Operaciones {
    //Constructor de Venta
    public Venta(double montoACambiar) {
        super(montoACambiar);
    }

    /**Sobreescritura de Metodo Calcular_Cambio**/
    @Override
    public void calcular_cambio() {
        setMontoCambiado(getMontoACambiar() / DatosClientes.tasaVenta);
    }
}