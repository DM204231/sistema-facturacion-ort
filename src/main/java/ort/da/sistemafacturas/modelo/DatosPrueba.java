package ort.da.sistemafacturas.modelo;

import ort.da.sistemafacturas.servicios.ServicioClientes;
import ort.da.sistemafacturas.servicios.ServicioFacturas;
import ort.da.sistemafacturas.servicios.ServicioStock;

public class DatosPrueba {
    
    public static synchronized void cargar() {
        ServicioStock sStock = ServicioStock.getInstancia();
        ServicioClientes sClientes = ServicioClientes.getInstancia();
        ServicioFacturas sFacturas = ServicioFacturas.getInstancia();

        Proveedor[] proveedores = agregarProveedores(sStock,
                "Ferromundo S.A.", "Bulonera Central S.R.L.", "Herramientas del Plata");

        Producto[] productos = agregarProductos(sStock, proveedores, new Object[][] {
                { "Martillo carpintero 16oz", 1890, 80, 0 },
                { "Destornillador Phillips PH2", 790, 140, 2 },
                { "Taladro percutor 650W", 25990, 25, 2 },
                { "Juego de mechas metal x10", 4690, 60, 2 },
                { "Caja de tornillos 6x50 (100u)", 3290, 200, 1 },
                { "Tarugo nylon 8mm (50u)", 1590, 180, 1 },
                { "Pintura latex interior 20L", 35990, 35, 0 },
                { "Cinta teflon 12mm", 490, 240, 1 },
                { "Llave francesa 10", 5490, 70, 2 },
                { "Silicona neutra transparente", 2790, 110, 0 }
        });

        Cliente[] clientes = agregarClientes(sClientes, new String[][] {
                { "Obras y Reformas S.R.L.", "1234567", "obrasyreformas@mail.com" },
                { "Carlos Mendez", "2345678", "carlos@mail.com" },
                { "Lucia Fernandez", "3456789", "lucia@mail.com" }
        });

        for (int i = 0; i < 2; i++) {
            Factura factura = new Factura(clientes[i % clientes.length]);
            int p1 = i % productos.length;
            int p2 = (i * 3 + 1) % productos.length;
            int p3 = (i * 7 + 2) % productos.length;

            factura.agregar(i % 4 + 1, productos[p1]);
            factura.agregar(i % 3 + 2, productos[p2]);

            if (p3 != p1 && p3 != p2) {
                factura.agregar(i % 2 + 1, productos[p3]);
            }

            sFacturas.agregar(factura);
        }

        // Factura de prueba para el Ejercicio 4:
        // productos[7] = "Cinta teflon 12mm", el producto más barato.
        Factura facturaProductoMasBarato = new Factura(clientes[0]);
        facturaProductoMasBarato.agregar(1, productos[7]);
        sFacturas.agregar(facturaProductoMasBarato);
    }

    private static Proveedor[] agregarProveedores(ServicioStock stock, String... nombres) {
        Proveedor[] proveedores = new Proveedor[nombres.length];

        for (int i = 0; i < nombres.length; i++) {
            proveedores[i] = new Proveedor(nombres[i]);
            stock.agregarProveedor(proveedores[i]);
        }

        return proveedores;
    }

    private static Producto[] agregarProductos(ServicioStock stock, Proveedor[] proveedores, Object[][] datos) {
        Producto[] productos = new Producto[datos.length];

        for (int i = 0; i < datos.length; i++) {
            productos[i] = stock.crearProducto(
                    (String) datos[i][0],
                    (int) datos[i][1],
                    (int) datos[i][2],
                    proveedores[(int) datos[i][3]]
            );
        }

        return productos;
    }

    private static Cliente[] agregarClientes(ServicioClientes clientesSistema, String[][] datos) {
        Cliente[] clientes = new Cliente[datos.length];

        for (int i = 0; i < datos.length; i++) {
            clientes[i] = new Cliente(datos[i][0], datos[i][1], datos[i][2]);
            clientesSistema.agregar(clientes[i]);
        }

        return clientes;
    }
}