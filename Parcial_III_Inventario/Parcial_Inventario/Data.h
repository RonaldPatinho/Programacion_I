#ifndef DATA_H
#define DATA_H

#include "Producto.h"
#include "Transacciones.h"
#include <vector>


class Data {
private:
    std::vector<std::string> movimientos;
    std::vector<Producto> productos;

public:
    Data() {
        movimientos.push_back("A01 10289285");
        movimientos.push_back("A01 20643961");
        movimientos.push_back("A01 30851");
        movimientos.push_back("A01 46726");
        movimientos.push_back("A03 53627");
        movimientos.push_back("A03 39802");
        movimientos.push_back("A03 2023556");
        movimientos.push_back("A02 6135928");
        movimientos.push_back("A02 2285696");
        movimientos.push_back("A02 14471");
        movimientos.push_back("A02 29314");

        productos.push_back(Producto("33-50-90", 50, 90, "Franela de caballero Adidas"));
        productos.push_back(Producto("32-180-250", 180, 250, "Mono de dama Adidas"));
        productos.push_back(Producto("30-140-220", 140, 220, "Conjunto de mono de nino Puma"));
    }

    std::vector<std::string> getMovimientos() const { return movimientos; }
    std::vector<Producto> getProductos() const { return productos; }
};

#endif

