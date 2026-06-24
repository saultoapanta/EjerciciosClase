package Ejercicio;

import javax.swing.JOptionPane;

public class ejercicio1 {
//1. el usuario ingrese un numero y comprobar si el numero se encuentra en la lista de n primos 
// e imprimir si es primo o no
    
    public static void main(String[] args) {
        int n = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero total"));
        int[] primos = new int[n];
        int contador = 0;
        int numero = 0;
        while (contador < n) {
            boolean esPrimo = true; 
            for (int i = 2; i < numero; i++) {
                if (numero % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo) {
                primos[contador] = numero;
                contador++;
            }
        }
        int buscar = Integer.parseInt(JOptionPane.showInputDialog("Ingresa nmero a verificar:"));
        boolean encontrado = false;
        for (int i = 0; i < n; i++) {
            if (primos[i] == buscar) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            JOptionPane.showMessageDialog(null, buscar + " es primo");
        } else {
            JOptionPane.showMessageDialog(null, buscar + " no es primo");
        }
    }
}
