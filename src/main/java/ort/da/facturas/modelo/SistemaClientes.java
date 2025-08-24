/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ort.da.facturas.modelo;

import java.util.ArrayList;

/**
 *
 * @author magda
 */
public class SistemaClientes {
    
    private static SistemaClientes instancia = new SistemaClientes();

    private ArrayList<Cliente> clientes = new ArrayList();
    
    public static SistemaClientes getInstancia() {
        return instancia;
    }

    private SistemaClientes() {
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }
    
    
    public void agregar(Cliente c){
        clientes.add(c);
    }
    
   public ArrayList<Cliente> clientesNoCompraronProductoMasBarato(){
        ArrayList<Cliente> resultado = new ArrayList();
        Producto masBarato = SistemaStock.getInstancia().productoMasBarato();
        for(Cliente c : clientes){
            if(!SistemaFacturas.getInstancia().clienteComproProducto(c, masBarato)){
                resultado.add(c);
            }
            
        }
        return resultado;
    }
      
   
    public Cliente clienteGastoMasEn(Producto p){
        Cliente mayor = null;
        float gasto,gastoMayor=-1;
        for(Cliente c:clientes){
            gasto = SistemaFacturas.getInstancia().clienteGastoEn(c,p);
            if(gasto>gastoMayor){
                gastoMayor=gasto;
                mayor=c;
      
            }
        }
        return mayor;
    }
   
   
    
    public ArrayList<Cliente> clientesGastaronMasDeEn(float monto,Producto p){
         ArrayList<Cliente> resultado = new ArrayList();
          for(Cliente c:clientes){
              if(SistemaFacturas.getInstancia().clienteGastoEn(c, p)>monto){
                  resultado.add(c);
              }
          }
          return resultado;
    }
    
}
