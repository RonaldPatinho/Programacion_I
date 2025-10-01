package suscriptores;

/**Clase cliente **/
public class Clientes {
    private String codigo;
    private String apellido;

    /**Constructor de la clase Clientes**/
    public Clientes(String codigo, String apellido) {
        this.codigo = codigo;
        this.apellido = apellido;
    }

    /**Metodos Setter de codigo y apellido**/
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    
    /**Metodos Getter Codigo y Apellido **/
    public String getCodigo() {
        return codigo;
    }
    public String getApellido() {
        return apellido;
    }


}