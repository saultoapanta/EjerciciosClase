
package Ejercicio;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Libro[] listaLib= new Libro[5];
        for (int i = 0; i < 5; i++) {
            Libro l = new Libro();
            l.setCodigo(Integer.parseInt(JOptionPane.showInputDialog("ingrese codigom del libro")));
            l.setTitulo(JOptionPane.showInputDialog("ingrese el titulo dle libro"));
            l.setEditorial(JOptionPane.showInputDialog("ingrese la editorial"));
            l.setAutor(JOptionPane.showInputDialog("ingrese el autor"));
            l.imprimir();
            listaLib[i]=l;
        }
        
        Persona[] listaPer= new Persona[5];
        for (int i = 0; i < 5; i++) {
            Persona u=new Persona();
            u.setCedula(Integer.parseInt(JOptionPane.showInputDialog("ingrese la cedula")));
            u.setNombres(JOptionPane.showInputDialog("ingrese los nombres"));
            u.setTelefono(Integer.parseInt(JOptionPane.showInputDialog("ingrese el numeor de telefono")));
            u.setSexo(JOptionPane.showInputDialog("ingrese el sexo(M/F)").charAt(0));
            for (int j = 0; j < 3; j++) {
                int indice = Integer.parseInt(JOptionPane.showInputDialog(
                    "Persona " + u.getNombres() + "\n" +
                    "Elige el libro " + (j+1) + " (ingresa 1 al 5):")) - 1;
                u.agreLib(listaLib[indice]);
            }
            u.imprimir();
            listaPer[i]=u;
        }
        String reporte = "=== Persona - Libros ===\n\n";
        for (int i = 0; i < 5; i++) {
            reporte += listaPer[i].getNombres() + " leyó:\n";
            Libro[] lb = listaPer[i].getLibros();
            for (int j = 0; j < 3; j++) {
                reporte += "   - " + lb[j].getTitulo() + "\n";
            }
            reporte += "\n";
        }
        JOptionPane.showMessageDialog(null, reporte);
    }
}
