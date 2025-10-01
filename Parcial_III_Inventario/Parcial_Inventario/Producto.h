#ifndef PRODUCTO_H
#define PRODUCTO_H

#include <iostream>
#include <string>


class Producto {
private:
    std::string codigo;
    double costo;
    double precioVenta;
    std::string descripcion;

public:
    Producto(std::string c, double co, double pv, std::string d) 
        : codigo(c), costo(co), precioVenta(pv), descripcion(d) {}

    void mostrar() const {
        std::cout << codigo << "-" << costo << "-" << precioVenta << "-" << descripcion << std::endl;
    }

    std::string getCodigo() const { return codigo; }
    double getCosto() const { return costo; }
    double getPrecioVenta() const { return precioVenta; }
};

#endif

