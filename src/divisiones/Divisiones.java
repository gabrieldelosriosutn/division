/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package divisiones;

import java.util.Scanner;

/**
 *
 * @author gabriel
 */
public class Divisiones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double numero1;
        Double numero2;
        
        System.out.print("Ingrese un número: ");
        numero1 = Double.parseDouble(scanner.nextLine());
        System.out.print("Ingrese un número: ");
        numero2 = Double.parseDouble(scanner.nextLine());
        
        System.out.println(numero1/numero2);
    }
}