/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package equipo2tap;

import java.util.Scanner;

/**
 *
 * @author gugul
 */
public class Equipo2TAP {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingresa la altura del rectangulo:");
        int alt=sc.nextInt();
        System.out.println("Ingresa el ancho del rectangulo:");
        int anch=sc.nextInt();

        for (int i = 0; i < alt; i++) {
            for (int j = 0; j < anch; j++) {
                System.out.print("*");
            }
            System.out.println();
        }



        System.out.println("Ingresa el tamaño del hexagono");
        int tam=sc.nextInt();

        for (int i = 0; i < tam; i++) {
            // Espacios
            for (int j = 0; j < tam - i - 1; j++) {
                System.out.print(" ");
            }
            // Asteriscos
            for (int j = 0; j < tam + 2 * i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = tam - 2; i >= 0; i--) {
            for (int j = 0; j < tam - i - 1; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < tam + 2 * i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
