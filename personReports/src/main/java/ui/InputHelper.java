/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.InputMismatchException;

/**
 *
 * @author bill
 */
public class InputHelper {
    /**
     * Crea un canal de lectura único.
     * Toma la entrada de la consola (System.in), la convierte a texto,
     * y le añade un buffer (memoria temporal) para leer líneas rápidamente.
     */
    public static final BufferedReader reader = 
            new BufferedReader(new InputStreamReader(System.in));
    
    /**
     * Lee una línea de texto del usuario usando BufferedReader.
     * @param prompt El mensaje a mostrar al usuario.
     * @return La cadena de texto ingresada, sin espacios iniciales/finales.
     * @throws IOException Si ocurre un error de I/O.
     */
    public static String readStringInput(String prompt) throws IOException{
        System.out.print(prompt + ": ");
        
        String input = reader.readLine();
        
        return input != null ? input.trim() : "";
    }
    
    /**
     * Lee una cadena, la convierte a entero y lanza excepciones.
     * @param prompt El mensaje a mostrar al usuario.
     * @return El número entero ingresado.
     * @throws IOException Si ocurre un error de I/O.
     * @throws InputMismatchException Si la entrada no es un número.
     */
    public static int readIntInput(String prompt) throws IOException, InputMismatchException{
        String text = readStringInput(prompt);
        
        if (text.isEmpty()) {
            return 0;
        }
        
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new InputMismatchException("Debe ingresar un número entero válido.");
        }
    }
    
    /**
     * Lee una cadena, la convierte a float y lanza excepciones.
     * @param prompt El mensaje a mostrar al usuario.
     * @return El número flotante (float) ingresado.
     * @throws IOException Si ocurre un error de I/O.
     * @throws InputMismatchException Si la entrada no es un número.
     */
    public static float readFloatInput(String prompt) throws IOException, InputMismatchException{
        String text = readStringInput(prompt);
        
        if (text.isEmpty()){
            return 0.0f;
        }
        
        try {
            return Float.parseFloat(text);
        } catch(NumberFormatException e) {
            throw new InputMismatchException("Debe ingresar un número decimal válido.");
        }
    }
}
