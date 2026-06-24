/*4. ingresar una oracion y cada carecter de esa oracion ocupara una posicion de esa lista
contabilizar cuantas vocales, cuantas consonantes y cuantos espacios tiene una oracion */
package Ejercicio;

import javax.swing.JOptionPane;


public class ejercicio4 {
    public static void main(String[] args) {
          // 1. Ingresar la oración
        String oracion = JOptionPane.showInputDialog("Ingrese una oración:");

        // 2. Guardar cada caracter en un arreglo
        char[] lista = new char[oracion.length()];
        for (int i = 0; i < oracion.length(); i++) {
            lista[i] = oracion.charAt(i);  // cada letra ocupa una posición
        }

        // 3. Contadores
        int vocales     = 0;
        int consonantes = 0;
        int espacios    = 0;

        // 4. Recorrer el arreglo y clasificar cada caracter
        for (int i = 0; i < lista.length; i++) {

            char c = Character.toLowerCase(lista[i]); // convertir a minúscula para comparar

            if (c == ' ') {
                espacios++;

            } else if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vocales++;

            } else if (c >= 'a' && c <= 'z') {
                consonantes++;
            }
        }

        // 5. Mostrar resultado
        JOptionPane.showMessageDialog(null,
            "=== Resultado ===\n\n" +
            "Oración:      " + oracion + "\n\n" +
            "Vocales:      " + vocales     + "\n" +
            "Consonantes:  " + consonantes + "\n" +
            "Espacios:     " + espacios
        );
    }
    
}
