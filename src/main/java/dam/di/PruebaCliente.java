/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di;

public class PruebaCliente {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Cristian Martín", "Centro, Granada", 78, 4.5, "Granada", "Presencial", true);
        System.out.println(cliente);

        cliente.setModalidad("Ambos");
        cliente.setDisponible(false);
        System.out.println("Nueva modalidad: " + cliente.getModalidad() + " · ¿Disponible? " + cliente.isDisponible());
    }
}

