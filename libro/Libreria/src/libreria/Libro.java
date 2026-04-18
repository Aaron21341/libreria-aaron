package libreria;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.Scanner;

public class Libro {
    float precio;
    String titulo, autor, editorial, fecha;


    
   protected Libro(){
    System.out.println("libro vacio");
   }
    
     protected  Libro(String tit, String aut, String edit, float price, String fPub ){
        this.titulo=tit;
        this.autor=aut;
        this.editorial=edit;
        this.precio=price;
        this.fecha=fPub;


    }

    public Libro(String tit) {
        this.titulo=tit;
       
    }
    public Libro(float price){
        this.precio=price;
    }

    public void infoLibro(){
        System.out.println("1. Informacion del libro"+this.titulo);
        System.out.println("2. Autor :"+this.autor);
        System.out.println("3. Editorial :"+this.editorial);
        System.out.println("4. Fecha de publicacion :"+this.fecha);
        System.out.println("5. precio :"+this.precio);
    }

   
    public void adquirirLibro(){
        
    }
   
    
    //settters
    protected void setTitulo(String tit){
        this.titulo=tit;
    }
     protected void setAutor(String aut){
        this.autor=aut;
    }
      protected void setEditorial(String edit){
        this.editorial=edit;
    }
        protected void setPrecio(float price){
        this.precio=price;
    }
         protected void setFPub(String fPub){
        this.fecha=fPub;
    }

    //getters

    public String getTitulo (){
        return this.titulo;
    }
    public String getAutor (){
        return this.autor;
    }
    public String getEditorial (){
        return this.editorial;
    }
    public float getPrecio (){
        return this.precio;
    }
    public String getFPub (){
        return this.fecha;
    }
    public String datosLibro(){
        return "Titulo: "+this.titulo+"\nAutor: "+this.autor+"\nEditorial: "+this.editorial+"\nPrecio: $"+this.precio+"\nFecha de publicacion:"+this.fecha;
        
    }
}