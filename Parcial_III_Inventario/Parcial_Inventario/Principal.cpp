#include <iostream>
#include "Data.h"
#include "Producto.h"
#include "Transacciones.h"

void registrarTransaccion() {
    std::cout << "\nIngrese el tipo de transaccion (1: Compras, 2: Ventas, 3: Cargos, 4: Descargos):\n";
    int tipo;
    std::cin >> tipo;
    
    std::string codigoProducto, codigoProveedorCliente;
    int dia, cantidad;
    
    switch (tipo) {
        case 1: 
            std::cout << "\nIngrese codigo del producto: ";
            std::cin >> codigoProducto;
            std::cout << "Ingrese codigo del proveedor: ";
            std::cin >> codigoProveedorCliente;
            std::cout << "Ingrese dia de compra: ";
            std::cin >> dia;
            std::cout << "Ingrese cantidad comprada: ";
            std::cin >> cantidad;
            break;
        case 2:
            std::cout << "\nIngrese codigo del producto: ";
            std::cin >> codigoProducto;
            std::cout << "Ingrese codigo del cliente: ";
            std::cin >> codigoProveedorCliente;
            std::cout << "Ingrese dia de venta: ";
            std::cin >> dia;
            std::cout << "Ingrese cantidad vendida: ";
            std::cin >> cantidad;
            break;
        case 3:
            std::cout << "\nIngrese codigo del producto: ";
            std::cin >> codigoProducto;
            std::cout << "Ingrese dia del cargo: ";
            std::cin >> dia;
            std::cout << "Ingrese cantidad ajustada: ";
            std::cin >> cantidad;
            break;
        case 4:
            std::cout << "\nIngrese codigo del producto: ";
            std::cin >> codigoProducto;
            std::cout << "Ingrese dia del descargo: ";
            std::cin >> dia;
            std::cout << "Ingrese cantidad ajustada: ";
            std::cin >> cantidad;
            break;
        default:
            std::cout << "Opcion no admitida." << std::endl;
            break;
    }
}

void mostrarMovimientos(const Data& data) {
    std::cout << "\nEn movimientos:" << std::endl;
    std::vector<std::string> movimientos = data.getMovimientos();
    for (size_t i = 0; i < movimientos.size(); ++i) {
        std::cout << movimientos[i] << std::endl;
    }
}

void mostrarProductos(const Data& data) {
    std::cout << "\nEn productos:" << std::endl;
    std::vector<Producto> productos = data.getProductos();
    for (size_t i = 0; i < productos.size(); ++i) {
        productos[i].mostrar();
    }
}

int main() {
    Data data;
    int opcion;

    do {
        std::cout << "\nBienvenido. Que desea realizar? \n" << std::endl;
        std::cout << "1. Registrar una transaccion" << std::endl;
        std::cout << "2. Datos de Movimientos" << std::endl;
        std::cout << "3. Datos de Productos" << std::endl;
        std::cout << "4. Salir" << std::endl;
        std::cin >> opcion;

        switch (opcion) {
            case 1:
                registrarTransaccion();
                break;
            case 2:
                mostrarMovimientos(data);
                break;
            case 3:
                mostrarProductos(data);
                break;
            case 4:
                std::cout << "Saliendo..." << std::endl;
                break;
            default:
                std::cout << "Opcion no admitida." << std::endl;
                break;
        }
    } while (opcion != 4);

    return 0;
}

