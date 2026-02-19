/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author gugul
 */

public class figurasModels {

    public String generarRectangulo(int altura, int ancho) {
        StringBuilder figura = new StringBuilder();

        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < ancho; j++) {
                figura.append("*");
            }
            figura.append("\n");
        }

        return figura.toString();
    }

    public String generarHexagono(int tam) {
        StringBuilder figura = new StringBuilder();

        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam - i - 1; j++) {
                figura.append(" ");
            }
            for (int j = 0; j < tam + 2 * i; j++) {
                figura.append("*");
            }
            figura.append("\n");
        }

        for (int i = tam - 2; i >= 0; i--) {
            for (int j = 0; j < tam - i - 1; j++) {
                figura.append(" ");
            }
            for (int j = 0; j < tam + 2 * i; j++) {
                figura.append("*");
            }
            figura.append("\n");
        }

        return figura.toString();
    }
}
