package ort.da.sistemafacturas.modelo;

import lombok.Getter;
import lombok.Setter;

public class Cliente {

    @Getter
    @Setter
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "\nCliente{" + "nombre=" + nombre + '}';
    }
}
