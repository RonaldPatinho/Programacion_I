#ifndef TRANSACCIONES_H
#define TRANSACCIONES_H

class Transacciones {
public:
    virtual void procesar() = 0;
};

class Compras : public Transacciones {
private:
    std::string codigoProducto;
    std::string codigoProveedor;
    int diaCompra;
    int cantidadComprada;

public:
    Compras(std::string cp, std::string cpp, int dc, int c)
        : codigoProducto(cp), codigoProveedor(cpp), diaCompra(dc), cantidadComprada(c) {}

    void procesar()  {
    }
};

class Ventas : public Transacciones {
private:
    std::string codigoProducto;
    std::string codigoCliente;
    int diaVenta;
    int cantidadVendida;

public:
    Ventas(std::string cp, std::string cc, int dv, int c)
        : codigoProducto(cp), codigoCliente(cc), diaVenta(dv), cantidadVendida(c) {}

    void procesar()  {
    }
};

class Cargos : public Transacciones {
private:
    std::string codigoProducto;
    int diaCargo;
    int cantidadAjustada;

public:
    Cargos(std::string cp, int dc, int c)
        : codigoProducto(cp), diaCargo(dc), cantidadAjustada(c) {}

    void procesar()  {
    }
};

class Descargos : public Transacciones {
private:
    std::string codigoProducto;
    int diaDescargo;
    int cantidadAjustada;

public:
    Descargos(std::string cp, int dd, int c)
        : codigoProducto(cp), diaDescargo(dd), cantidadAjustada(c) {}

    void procesar()  {
    }
};

#endif

