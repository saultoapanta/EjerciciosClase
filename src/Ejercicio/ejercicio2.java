/*2. ingresar dos listas con numeros decimales y multiplicar 
la primera posicion de la lista 1 con la ultima posicion de la lista 2 */
package Ejercicio;

import javax.swing.JOptionPane;

public class ejercicio2 {
    public static void main(String[] args) {
        float[] numero1=new float[10];
        for (int i = 0; i < 10; i++) {
            numero1[i]= Float.parseFloat(JOptionPane.showInputDialog("ingre un numero decimal "+(i+1)));
            
        }
        float[] numero2 = new float[10];
        for (int i = 0; i < 10; i++) {
            numero2[i]= Float.parseFloat(JOptionPane.showInputDialog("ingrese otro numero "+(i+1)));
        }
        
        float[] numero3 = new float[10];
        String resultado= "Resultado:\n\n";
        for (int i = 0; i < 10; i++) {
            int j = 9-i;
            numero3[i]= numero1[i]*numero2[j];
            resultado=resultado + numero1[i] + " x " + numero2[j] + " = " + numero3[i] + "\n";
          
        }
       JOptionPane.showMessageDialog(null, resultado);
    }
    
}
