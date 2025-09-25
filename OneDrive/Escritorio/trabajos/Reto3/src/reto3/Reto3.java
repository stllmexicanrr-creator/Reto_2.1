/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reto3;           // Programa que muestra un menu, y sale con la opciones 3

/**
 *
 * @author Manuel Soto (Stll)
 */
import java.util.Scanner;

public class Reto3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        // Crea un objeto Scanner para leer la entrada del usuario desde la consola.
        Scanner leer = new Scanner(System.in);
        // Declara la variable 'opcion' para almacenar la selección del menú del usuario.
        int opcion;
        
        // Inicia un bucle do-while que se ejecuta al menos una vez.
        do {
            // Imprime las opciones del menú en la consola.
            System.out.println("1)..Saludo");
            System.out.println("2)..Despedida");
            System.out.println("3)..Salir");
            
            // Lee el número entero que el usuario ingresa y lo asigna a la variable 'opcion'.
            opcion = leer.nextInt();
            
            // Usa una declaración switch para manejar las diferentes opciones del menú.
            switch (opcion){
                case 1:
                    // Si el usuario ingresa '1', imprime un saludo.
                    System.out.println("Hola Compañeros");
                    System.out.println("***********************");
                    break; // Termina la ejecución de este caso.
                case 2:
                    // Si el usuario ingresa '2', imprime un mensaje de despedida.
                    System.out.println("Hasta Luego, Regresa Pronto");
                    System.out.println("***********************");
                    break; // Termina la ejecución de este caso.
                // El caso 3 no tiene un bloque de código porque la condición del bucle do-while
                // se encarga de salir del programa cuando 'opcion' es 3.
            }
        // La condición del bucle. Continúa ejecutándose mientras 'opcion' no sea igual a 3.
        } while (opcion != 3);
        
        // Opcional: Cerrar el objeto Scanner para liberar recursos del sistema.
        leer.close();
    }
}


      