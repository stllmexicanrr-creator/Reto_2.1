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
import java.util.Scanner;
public class Reto_21 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner leer=new Scanner (System.in);
        
        String nombre,categoria;
        double precio,descuento,preciofinal;
        
        System.out.println("Ingresa el nombre del producto: ");
        nombre=leer.next();
        System.out.println("Ingresa el precio del producto: ");
        precio=leer.nextDouble();
               
        System.out.println("Ingresa la categoria del producto: ");
        categoria=leer.next();
        System.out.println("Descuento del producto %: ");
        descuento=leer.nextDouble();
        preciofinal=precio - (precio * (descuento /100));
        
        System.out.println("Nombre: "+nombre);
        System.out.println("Categoria: "+categoria);
        System.out.println("(Precio Original $: "+precio);
        System.out.println("Descuento Aplicado %: "+descuento);
        System.out.println("Precio final $"+preciofinal);
    }
    
   }