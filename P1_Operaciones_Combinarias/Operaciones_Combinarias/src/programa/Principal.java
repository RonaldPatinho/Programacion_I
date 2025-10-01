package programa;

import cambios.*;
import data.DatosClientes;
import suscriptores.Clientes;
import java.io.*;
import java.text.DecimalFormat;
import java.util.Scanner;


/**Clase Principal implementa interfaz de DatosClientes**/
public class Principal implements DatosClientes {
    //Atributos privados
    private Clientes[] clientesObj;
    private OperacionesPorCliente[] operacionesPorCliente;
    
    //Sobreescritura del metodo separar
    @Override
    public void separar() {
        
        clientesObj = new Clientes[clientes.length];
        operacionesPorCliente = new OperacionesPorCliente[clientes.length];
        //Bucle for que recorre la lista de los clientes
        for (int i = 0; i < clientes.length; i++) {
            /**Separador para los datos de los clientes en apellido, codigo, cantOperacion**/
            String[] partes = split(clientes[i], '-');
            String apellido = partes[0];
            String codigo = partes[1];
            int cantidadOperaciones = Integer.parseInt(partes[2]);
            //Creacion del objeto cliente con uso de los atributos codigo y apellido
            Clientes cliente = new Clientes(codigo, apellido);
            clientesObj[i] = cliente;
            //Separador por medio de barras
            String[] datosOperaciones = split(partes[3], '/');
            Operaciones[] operaciones = new Operaciones[cantidadOperaciones];
            /**Bucle para procesar las operaciones de los clientes**/
            for (int j = 0; j < cantidadOperaciones; j++) {
                String[] operacion = split(datosOperaciones[j], ',');
                int tipoOperacion = Integer.parseInt(operacion[0]);
                double montoACambiar = Double.parseDouble(operacion[1]);
                /**Diferencia el tipo de operacion en 1 Compra, 2 Venta**/
                if (tipoOperacion == 1) { // Compra
                    operaciones[j] = new Compra(montoACambiar);
                } else if (tipoOperacion == 2) { // Venta
                    operaciones[j] = new Venta(montoACambiar);
                }
                
                operaciones[j].calcular_cambio();
            }
            //Almacena el cliente y sus operaciones
            operacionesPorCliente[i] = new OperacionesPorCliente(cliente, cantidadOperaciones, operaciones);
        }
    }

    /**Sobreescritura del Metodo imprimir, imprime la informacion de cada cliente y las operaciones**/
    @Override
    public void imprimir() {
        /**Bucle for para acceder a los objetos de la clase Cliente y objetos de operacionesPorCliente**/
        for (OperacionesPorCliente opc : operacionesPorCliente) {
            Clientes cliente = opc.getCliente();
            System.out.println("Cliente: " + cliente.getApellido() + " Codigo: " + cliente.getCodigo());

            double totalCompras = 0;
            double totalVentas = 0;
        /**Bucle for que muestra las Operaciones**/
            for (Operaciones op : opc.getOperaciones()) {
                /**Bucle for que itera las Operaciones**/
                if (op instanceof Compra) {
                    System.out.println("Compro " + formatearMonto(op.getMontoCambiado()) + " COP con " + formatearMonto(op.getMontoACambiar()) + " Bs");
                    totalCompras += op.getMontoACambiar();
                } else if (op instanceof Venta) {
                    System.out.println("Vendio " + formatearMonto(op.getMontoACambiar()) + " COP y obtuvo " + formatearMonto(op.getMontoCambiado()) + " Bs");
                    totalVentas += op.getMontoACambiar();
                }
            }
            /**Imprime el total de compras y ventas**/
            System.out.println("Total Bs comprados: " + formatearMonto(totalCompras));
            System.out.println("Total COP vendidos: " + formatearMonto(totalVentas));
            System.out.println();
        }
    }

    /**Conversion para cambiar el monto sin notación científica**/
    private String formatearMonto(double monto) {
        return new DecimalFormat("#,###").format(monto);
    }
    
    /**Metodo para escoger orden en mostrar los clientes**/
    public void cambiarOrdenClientes() {
    //Objeto scanner para recibir respuesta del usuario
    Scanner scanner = new Scanner(System.in);
    System.out.println("Elija el orden para mostrar los clientes:");
    System.out.println("1. Ordenar por Apellido (Ascendente)");
    System.out.println("2. Ordenar por Código (Ascendente)");
    System.out.println("3. Ordenar por Cantidad de Operaciones (Descendente)");
    int opcion = scanner.nextInt();
    //
    for (int i = 0; i < clientesObj.length - 1; i++) {
        for (int j = i + 1; j < clientesObj.length; j++) {
            boolean intercambio = false;
            
        //Switch que evalua la opcion escogida
            switch (opcion) {
                case 1:
                    if (clientesObj[i].getApellido().compareTo(clientesObj[j].getApellido()) > 0) {
                        intercambio = true;
                    }
                    break;
                case 2:
                    if (clientesObj[i].getCodigo().compareTo(clientesObj[j].getCodigo()) > 0) {
                        intercambio = true;
                    }
                    break;
                case 3:
                    if (operacionesPorCliente[i].getCantOperaciones() < operacionesPorCliente[j].getCantOperaciones()) {
                        intercambio = true;
                    }
                    break;
                default:
                    System.out.println("Opción no válida, se mantendrá el orden original.");
                    return;
            }

            if (intercambio) {
                
                Clientes tempCliente = clientesObj[i];
                clientesObj[i] = clientesObj[j];
                clientesObj[j] = tempCliente;

                OperacionesPorCliente tempOperaciones = operacionesPorCliente[i];
                operacionesPorCliente[i] = operacionesPorCliente[j];
                operacionesPorCliente[j] = tempOperaciones;
            }
        }
    }
}
    

    /**Metodo identificador tipo de operacion compra o venta**/
    public void mayor_operacion() {
        int totalCompras = 0;
        int totalVentas = 0;
        //Checa todas las operaciones, cuantas son compras y cuantas son ventas
        for (OperacionesPorCliente opc : operacionesPorCliente) {
            for (Operaciones op : opc.getOperaciones()) {
                if (op instanceof Compra) {
                    totalCompras++;
                } else if (op instanceof Venta) {
                    totalVentas++;
                }
            }
        }
        /**Determina la mayotia entre compras y ventas**/
        if (totalCompras > totalVentas) {
            System.out.println("La operación que reportó mayor cantidad es: Compras");
        } else {
            System.out.println("La operación que reportó mayor cantidad es: Ventas");
        }
    }
    /**Metodo para determinar que cliente tuvo la menor cantidad de COP en ventas**/
    public void menor_operacion() {
        Clientes menorCliente = null;
        double menorCOP = Double.MAX_VALUE;
        //Calcula entre todas las operaciones para determinar el total de COP
        for (OperacionesPorCliente opc : operacionesPorCliente) {
            double totalCOP = 0;

            for (Operaciones op : opc.getOperaciones()) {
                if (op instanceof Venta) {
                    totalCOP += op.getMontoACambiar();
                }
            }

            if (totalCOP < menorCOP) {
                menorCOP = totalCOP;
                menorCliente = opc.getCliente();
            }
        }
        /**Imprime al cliente con menor cantidad de COP**/
        if (menorCliente != null) {
            System.out.println("El cliente con menor cantidad de COP movilizados es: " + menorCliente.getApellido() + " con " + formatearMonto(menorCOP) + " COP");
        }
    }
    
    /**Metodo que divide las cadenas**/
    private String[] split(String cadena, char separador) {
        return cadena.split(String.valueOf(separador));
    }
    
    /**Metodo main para iniciar la ejecucion del programa**/
    public static void main(String[] args) {
        Principal principal = new Principal();
        principal.separar();
        principal.cambiarOrdenClientes();
        principal.imprimir();
        principal.mayor_operacion();
        principal.menor_operacion();
    }
}
