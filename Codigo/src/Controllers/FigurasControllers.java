/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controllers;

/**
 *
 * @author gugul
 */


import models.figurasModels;
import views.FigurasViews;

public class FigurasControllers {

    private figurasModels model;
    private FigurasViews view;

    public FigurasControllers(figurasModels model, FigurasViews view) {
        this.model = model;
        this.view = view;
    }

    public void iniciar() {
        int altura = view.pedirAltura();
        int ancho = view.pedirAncho();
        String rectangulo = model.generarRectangulo(altura, ancho);
        view.mostrarFigura(rectangulo);

        int tam = view.pedirTamHexagono();
        String hexagono = model.generarHexagono(tam);
        view.mostrarFigura(hexagono);
    }
}
