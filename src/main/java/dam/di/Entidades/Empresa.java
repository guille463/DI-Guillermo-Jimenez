/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di.Entidades;

public class Empresa {
    private String nombre;
    private String ubicacion;
    private int aniosExperiencia;
    private double resenas;
    private String categoria; // O provincia
    private String modalidad;
    private boolean verificado;

    public Empresa() {
    }

    public Empresa(String nombre, String ubicacion, int aniosExperiencia, double resenas, String categoria, String modalidad, boolean verificado) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.aniosExperiencia = aniosExperiencia;
        this.resenas = resenas;
        this.categoria = categoria;
        this.modalidad = modalidad;
        this.verificado = verificado;
    }

    // Getters y Setters (en NetBeans: Alt + Insert -> Getter and Setter...)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    public double getResenas() { return resenas; }
    public void setResenas(double resenas) { this.resenas = resenas; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }

    public boolean isVerificado() { return verificado; }
    public void setVerificado(boolean verificado) { this.verificado = verificado; }
}

