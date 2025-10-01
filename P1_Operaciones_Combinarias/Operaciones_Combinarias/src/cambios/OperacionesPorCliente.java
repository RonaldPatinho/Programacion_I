package cambios;
import suscriptores.Clientes;

/**Clase OperacionesPorCliente**/
public class OperacionesPorCliente {
    //Atributos privados
    private Clientes cliente;
    private int cantOperaciones;
    private Operaciones[] operaciones;

    /**Constructor de OperacionesPorCliente**/
    public OperacionesPorCliente(Clientes cliente, int cantOperaciones, Operaciones[] operaciones) {
        
        this.cliente = cliente;
        this.cantOperaciones = cantOperaciones;
        this.operaciones = operaciones;
    }

    /**Metodos Setter y Getter de cliente**/
    public void setCliente(Clientes cliente) {
        this.cliente = cliente;
    }
    public Clientes getCliente() {
        return cliente;
    }

    
    /**Metodos Setter y Getter de cantOperaciones**/
    public void setCantOperaciones(int cantOperaciones) {
        this.cantOperaciones = cantOperaciones;
    }
    public int getCantOperaciones() {
        return cantOperaciones;
    }

    
    /**Metodos Setter y Getter de operaciones**/
    public void setOperaciones(Operaciones[] operaciones) {
        this.operaciones = operaciones;
    }
    public Operaciones[] getOperaciones() {
        return operaciones;
    }
    
}