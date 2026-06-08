/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

/**
 *
 * @author keisi
 */
import model.Direccion;
import model.Empleado;
import model.Persona;
import java.util.Scanner;
import model.Rut;

public class Main {
    public static void main(String[] args) {
        Direccion direccion1 = new Direccion("Anibal Pinto", "Llanquihue", "Los Lagos", 585);
        Direccion direccion2 = new Direccion("Villa Federico Werner", "Llanquihue", "Los Lagos", 358);
        
        Empleado empleado1 = new Empleado("Laura Lombardia", new Rut ("19355324-7"), direccion1, "Secretaria");
        Empleado empleado2 = new Empleado("Lautaro Valencio", new Rut ("17777678-9"), direccion2, "Guia");
        
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese nombre: ");
            String nombre = teclado.nextLine();

        System.out.print("Ingrese RUT: ");
            String rutTexto = teclado.nextLine();

        System.out.print("Ingrese calle: ");
            String calle = teclado.nextLine();

        System.out.print("Ingrese ciudad: ");
            String ciudad = teclado.nextLine();

        System.out.print("Ingrese region: ");
            String region = teclado.nextLine();

        System.out.print("Ingrese numero: ");
            int numero = teclado.nextInt();
        
            Persona persona1 = null;
            
    /**
     * Scanners de ingreso de datos del usuario.
     */
            
     try {         
        Rut rutPersona = new Rut(rutTexto);
        
        Direccion direccionPersona = new Direccion(
                calle,
                ciudad,
                region,
                numero
        );
        persona1 = new Persona(
                nombre,
                rutPersona,
                direccionPersona
                
        );        
      } catch (IllegalArgumentException e) {
          System.out.println("Error: " + e.getMessage());
      }    
      
       System.out.println("--- REGISTRO DE PERSONAS Y EMPLEADOS ---");

        System.out.println("EMPLEADO 1:");
        System.out.println(empleado1); 
        System.out.println("---------------------------------------");

        System.out.println("EMPLEADO 2:");
        System.out.println(empleado2);
        System.out.println("---------------------------------------");

        System.out.println("PERSONA 1:");
        System.out.println(persona1);
        System.out.println("---------------------------------------");
    }
}
