/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dam.di.Config;

/**
 *
 * @author DAM
 */
public class Config {
      // Límites de longitud de campos
    public static final int MAX_LENGTH_DNI = 9;
    public static final int MAX_LENGTH_NOMBRE = 50;
    public static final int MAX_LENGTH_UBICACION = 100;

    // Rangos numéricos
    public static final int EDAD_MINIMA = 18;
    public static final int EDAD_MAXIMA = 120;
    public static final int EDAD_DEFECTO = 0;

    // Expresiones regulares (Regex) para validaciones
    public static final String REGEX_NOMBRE = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$";
    public static final String REGEX_DNI = "^[0-9]{8}[A-Z]$";

    // Valores por defecto para atributos no pedidos en el formulario
    public static final double RESENAS_DEFECTO = 0.0;
    public static final String MODALIDAD_DEFECTO = "";

    // Mensajes de error y aviso
    public static final String MSG_CAMPOS_VACIOS = "Por favor, rellena todos los campos obligatorios (*).";
    public static final String MSG_NOMBRE_INVALIDO = "El nombre solo puede contener letras y espacios.";
    public static final String MSG_DNI_INVALIDO = "El DNI debe tener 8 números seguidos de una letra (ej. 12345678A).";
    public static final String MSG_PROVINCIA_NO_SELECCIONADA = "Debes seleccionar una provincia de la lista.";
}
