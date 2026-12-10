/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di.PruebasEntidades;

import dam.di.Entidades.Cuidador;

public class PruebaCuidador {
    public static void main(String[] args) {
        Cuidador cuidador = new Cuidador("Elena García", "Zaidín, Granada", 6, 4.8, "Alzheimer / Demencia", "Interno", true);
        System.out.println(cuidador);

        cuidador.setValoracion(5.0);
        cuidador.setDisponible(false);
        System.out.println("Nueva valoración: " + cuidador.getValoracion() + " · ¿Disponible? " + cuidador.isDisponible());
    }
}

