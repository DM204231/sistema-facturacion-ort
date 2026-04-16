package ort.da.sistemafacturas.modelo;

import java.util.ArrayList;

import lombok.Getter;
import lombok.Setter;

public class Factura {

    @Getter
    @Setter
    private Cliente cliente;
    private ArrayList<LineaFactura> lineas;;

    public Factura(Cliente cliente) {
        lineas = new ArrayList<>();
        this.cliente = cliente;
    }

    public ArrayList<LineaFactura> getLineas() {
        return lineas;
    }

    public void agregar(int cantidad, Producto producto) {
        lineas.add(new LineaFactura(producto, cantidad));
    }

    @Override
    public String toString() {
        return "Factura{" + "cliente=" + cliente + ", lineas=" + lineas + '}';
    }

    public boolean tieneProducto(Producto producto) {

        for (LineaFactura l : lineas) {
            if (l.getProducto() == producto) {
                return true;
            }
        }
        return false;
    }

    public float totalGastoEn(Producto producto) {
        float total = 0;
        for (LineaFactura lf : lineas) {
            if (lf.getProducto() == producto) {
                total += lf.total();
            }
        }
        return total;
    }
}
