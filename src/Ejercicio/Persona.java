/*3. crear una lista de personas y una lista de libros, primeor codificar clase 
y relacionar cada Persona con almenos tres libros
se requiere saber que Persona leio que libro */

package Ejercicio;


public class Persona {
    private int cedula;
    private String nombres;
    private int telefono;
    private char sexo;
    private Libro[] libros;
    private int totalib;
    
    
    public Persona() {
        libros = new Libro[3];  
        totalib = 0;
    }
    
    public Persona(int cedula, String nombres, int telefono, char sexo){
        this.cedula =cedula;
        this.nombres = nombres;
        this.telefono = telefono;
        this.sexo= sexo;
        libros =new Libro[3];
        totalib=0; 
    }
    public void agreLib(Libro l) {
        if (totalib < 3) {
            libros[totalib] = l;
            totalib++;
        }
    }
    public Libro[] getLibros(){
        return libros;
    }
    
    public void imprimir(){
        System.out.println("-----PERSONA-------\n"+
                "su cedula: "+ cedula+"\nel nombre: "+nombres+"\nel telefono: "+ telefono+
                "\nsexo: "+sexo+"\ntotal libros: ");
        for (int i = 0; i < totalib; i++) {
            System.out.println("  " + (i + 1) + ". " + libros[i].getTitulo());
        }
    }
    
    public int getCedula(){
        return cedula;
    }
    public void setCedula(int cedula){
        this.cedula=cedula;
    }
    public String getNombres(){
        return nombres;
    }
    public void setNombres(String nombres){
        this.nombres=nombres;
    }
    public int getTelefono(){
        return telefono;
    }
    public void setTelefono(int telefono){
        this.telefono=telefono;
    }
    public char getSexo(){
        return sexo;
    }
    public void setSexo(char sexo){
        this.sexo=sexo;
    }
}
