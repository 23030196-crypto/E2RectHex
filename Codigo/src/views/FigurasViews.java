/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;

/**
 *
 * @author gugul
 */

import java.util.Scanner;

public class FigurasViews {
    private Scanner sc = new Scanner(System.in);

    public int pedirAltura() {
        System.out.println("Ingresa la altura del rectangulo:");
        return sc.nextInt();
    }

    public int pedirAncho() {
        System.out.println("Ingresa el ancho del rectangulo:");
        return sc.nextInt();
    }

    public int pedirTamHexagono() {
        System.out.println("Ingresa el tamaño del hexagono:");
        return sc.nextInt();
    }

    public void mostrarFigura(String figura) {
        System.out.println(figura);
    }
}

