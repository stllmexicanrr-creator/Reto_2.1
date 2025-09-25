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
import java.util.ArrayList;
import java.util.Scanner;
public class Tienda {
    public static void main(String[] args) {
    Scanner leern = new Scanner(System.in);
        ScannerProducto leer = new ScannerProducto();
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion = 0;

        do {
            System.out.println("1) Agregar producto");
            System.out.println("2) Imprimir en orden natural");
            System.out.println("3) Imprimir en orden inverso");
            System.out.println("4) Buscar producto");
            System.out.println("5) Eliminar producto");
            System.out.println("6) Salir ");
            System.out.print("Opcion: ");
            opcion = Integer.parseInt(leern.nextLine());

            switch(opcion){
                case 1:
                    Producto p = leer.nextProducto();
                    inventario.add(p);
                    break;

                case 2:
                    Imprime(inventario, false);
                    break;

                case 3:
                    Imprime(inventario, true);
                    break;

                case 4:
                    System.out.print("Ingrese el codigo del producto a buscar: ");
                    String codigo = leern.nextLine();
                    boolean encontrado = false;

                    for (Producto producto : inventario) {
                        if (producto != null && codigo.equalsIgnoreCase(producto.codigobarras)) {
                            System.out.println("Producto encontrado:");
                            System.out.println(producto);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("No se encontro ningun producto con ese codigo.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el codigo del producto a eliminar: ");
                    String codigoEliminar = leern.nextLine();
                    boolean eliminado = false;

                    for (int i = 0; i < inventario.size(); i++) {
                        Producto producto = inventario.get(i);
                        if (producto != null && codigoEliminar.equalsIgnoreCase(producto.codigobarras)) {
                            inventario.remove(i);
                            System.out.println("Producto eliminado correctamente.");
                            eliminado = true;
                            break;
                        }
                    }
                    if (!eliminado) {
                        System.out.println("No se encontro ningun producto con ese codigo.");
                    }
                    break;
            }

        } while(opcion != 6);
    }

    public static void Imprime(ArrayList<Producto> inventario, boolean isInverso){
        drawLinea();
        if(isInverso){
            System.out.println("INVENTARIO ORDEN INVERSO");
        } else {
            System.out.println("INVENTARIO ORDEN INGRESO");
        }
        drawLinea();
        System.out.printf("%-5s %-10s %-10s %-8s %-8s %-8s\n",
                "COD", "PRODUCTO", "CATEGORIA", "PRECIO",
                "DESC", "TOTAL");
        drawLinea();
        if(isInverso){
            for(int i = inventario.size() - 1; i >= 0; i--){
                Producto producto = inventario.get(i);
                if(producto != null)
                    System.out.println(producto);
            }
        } else {
            for(Producto producto : inventario){
                if(producto != null)
                    System.out.println(producto);
            }
        }
    }

    public static void drawLinea(){
        for(int i = 0; i < 51; i++)
            System.out.print("-");
        System.out.println("");
    }
}