package data;

/**Interfaz de DatosCliente**/
public interface DatosClientes {
    double tasaVenta = 0.10;
    double tasaCompra = 0.09;
    /**Atributo clientes con posibilidad de expandir los clientes**/
    String[] clientes = new String[]{
        "Perez-123-5-1,1000000/2,50000000/2,80000000/1,25000000/1,100000000/",
        "Avalos-456-1-1,175000000/",
        "Cotez-789-4-1,100000/1,600000/2,43000000/2,350000000/",
        "Castillo-159-2-1,300000/2,700000/"};
    
    /**Declaracion de Metodos**/
    void separar();
    void imprimir();
}
