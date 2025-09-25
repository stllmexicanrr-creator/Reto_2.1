/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reto_2.pkg1;

/**
 *
 * @author Manuel Soto (Stll)
 */
public class ScannerProducto {
     String nombre; 
    String categoria; 
    float precio; 
    private float descuento; 
    String codigobarras;
    
    public String toString(){
        String renglon = String.format("%-5s %-10s %-10s %6.2f %6.2f %6.2f ",
                codigobarras, nombre, categoria, precio, descuento,
                getPrecioFinal());
        
        return renglon;
    }   
    public void setDescuento(float descuento){
        this.descuento = descuento < 0 ? 0 : descuento; 
    }
    public float getPrecioFinal(){
        return precio - descuento; 
    }
    public String getCodigobarras() {
        return codigobarras;
    }
    public void setCodigobarras(String codigobarras) {
        this.codigobarras = codigobarras;
    }

    Producto nextProducto() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}

