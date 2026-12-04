/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di.PruebasEntidades;

import dam.di.Entidades.Empresa;

public class PruebaEmpresa {
    public static void main(String[] args) {
        Empresa empresa = new Empresa("Cuidados Sierra Nevada", "Chana, Granada", 12, 4.7, "Residencia y Domicilio", "Ambos", true);
        System.out.println(empresa);

        empresa.setResenas(4.9);
        empresa.setVerificado(false);
        System.out.println("Nueva valoración: " + empresa.getResenas() + " · ¿Verificada? " + empresa.isVerificado());
    }
}

