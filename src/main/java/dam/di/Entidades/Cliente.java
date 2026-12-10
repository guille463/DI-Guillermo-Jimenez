/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package dam.di.Entidades;

public class Cliente {
    private String nombre;
    private String ubicacion;
    private int edad;
    private double resenas;
    private String provincia;
    private String modalidad;
    private boolean disponible;
    private String dni;

    public Cliente() {
    }

    public Cliente(String nombre, String ubicacion, int edad, double resenas, String provincia, String modalidad, boolean disponible, String dni) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.edad = edad;
        this.resenas = resenas;
        this.provincia = provincia;
        this.modalidad = modalidad;
        this.disponible = disponible;
        this.dni = dni;
    }

    // Getters y Setters (en NetBeans: Alt + Insert -> Getter and Setter...)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public double getResenas() { return resenas; }
    public void setResenas(double resenas) { this.resenas = resenas; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }
    
     public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
