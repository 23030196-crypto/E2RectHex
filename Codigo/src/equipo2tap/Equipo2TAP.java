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
import Controllers.FigurasControllers;
import models.figurasModels;
import views.FigurasViews;

public class Equipo2TAP {
    public static void main(String[] args) {
        figurasModels model = new figurasModels();
        FigurasViews view = new FigurasViews();
        FigurasControllers controller = new FigurasControllers(model, view);

        controller.iniciar();
    }
}