
package Ejercicio;

public class Libro {
    private int codigo;
    private String titulo;
    private String editorial;
    private String autor;
    
    public Libro(){
    }
    
    public Libro(int codigo, String titulo, String editorial, String autor){
        this.codigo=codigo;
        this.titulo=titulo;
        this.editorial=editorial;
        this.autor=autor;
    }
    public void imprimir(){
        System.out.println("-------Libros-------\n"+
                "codigo: "+codigo+"\nel titulo: "+titulo+"\nla editorial: "+editorial+"\nsu autor: "+autor);
    }
    
    public int getCodigo(){
        return codigo;
    }
    public void setCodigo(int codigo){
        this.codigo=codigo;
    }
    public String getTitulo(){
        return titulo;
    }
    public void setTitulo(String titulo){
        this.titulo=titulo;
    }
    public String getEditorial(){
        return editorial;
    }
    public void setEditorial(String editorial){
        this.editorial=editorial;
    }
    public String getAutor(){
        return autor;
    }
    public void setAutor(String autor){
        this.autor=autor;
    }
}
