package libreria;

public class Autor {
    String nombre, web, email;

    protected void infoAutores(){
        System.out.println("Informacion de un autor"+this.nombre);
    }

    protected void agregarrAutor(){
        System.out.println("Agregando un autor...");
    }
    protected void editarAutor(){
        System.out.println("Editando la informacion del autor"+this.nombre);
    }

    protected void eliminarAutor(){
        System.out.println("Eliminando un autor"+this.nombre);
    }
    //setters
    protected void setNombre (String nombre){
        this.nombre= nombre;
    }
    protected void setWeb (String web){
        this.web= web;
    }
    protected void setEmail (String email){
        this.email= email;
    }

    //getters
    public String getNombre(){
        return this.nombre;
    }
    public String getWeb(){
        return this.web;
    }
    public String getEmail(){
        return this.email;
    }
}