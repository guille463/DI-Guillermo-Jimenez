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
    
    
  // ==========================================
    // CONSTANTES PARA EMPRESA
    // ==========================================
    public static final int MAX_LENGTH_CIF = 9;
    public static final int MAX_LENGTH_NOMBRE_EMPRESA = 80;

    // Rango de Años de experiencia
    public static final int EXPERIENCIA_INICIAL = 0;
    public static final int EXPERIENCIA_MINIMA = 1;   // Pon 0 si permites empresas recién creadas
    public static final int EXPERIENCIA_MAXIMA = 150;

    // Regex para Empresa (permite letras, números, puntos, guiones, etc. y CIF español)
    public static final String REGEX_NOMBRE_EMPRESA = "^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,&-]+$";
    public static final String REGEX_CIF = "^[ABCDEFGHJKLMNPQRSUVW][0-9]{7}[0-9A-J]$";

    // Mensajes de error específicos de Empresa
    public static final String MSG_NOMBRE_EMPRESA_INVALIDO = "El nombre de la empresa contiene caracteres no válidos.";
    public static final String MSG_CIF_INVALIDO = "El CIF debe tener 1 letra válida, 7 números y 1 dígito/letra de control (ej. B12345678).";
    public static final String MSG_EXPERIENCIA_INVALIDA = "Los años de experiencia deben estar entre " + EXPERIENCIA_MINIMA + " y " + EXPERIENCIA_MAXIMA + ".";
}
