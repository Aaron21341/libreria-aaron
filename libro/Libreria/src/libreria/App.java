package libreria  ;
import java.util.Scanner;
import java.util.ArrayList;
public class App {
      

    public static void main(String[] args) throws Exception {
        //declaraciones
        ArrayList<Libro> libros= new ArrayList<Libro>();
        ArrayList<Autor> autores=new ArrayList<Autor>();
        ArrayList<Editorial> editoriales= new ArrayList<Editorial>();

        libros.add(new Libro("Querido John", "Nicolas Spark", "RG Editorial", 499.99f, "07/08/2012"));
        libros.add(new Libro("The last crypt", "Fernando Gamboa", "FG Editorial", 699.99f, "07/01/2010"));
        libros.add(new Libro("Padre rico, Padre pobre", "Robert Kiyosaki", "RK Editorial", 459.99f, "07/01/2005"));
        libros.add(new Libro("Los fuera de serie", "Malcom Gadwell", "MG Editorial", 500f, "01/01/1990"));

      
  

       Autor autor=new Autor();
       Editorial editorial=new Editorial();


          String readTitulo, readAutor, readEditorial, readFPub, confirm="s";
          float readPrecio;
          int opc=0, opc2=0, numLib;
          Scanner entrada= new Scanner(System.in);
       
          System.out.println("Bienvenidos al sistema de administracion de la Libreria");
        while (opc!=4) {

        
        System.out.println("Escribe el numero de la seccion que deseas ver");
        System.out.println("1. Libros");
        System.out.println("2. Autores");
        System.out.println("3. Editoriales");
        System.out.println("4. Salir");
        opc= entrada.nextInt();
        entrada.nextLine();
        switch (opc) {
            case 1:
                while (opc2!=5) {
                System.out.println("**Administrador de libros***");
                System.out.println("Escribe el numero de lo que quieras hacer");
                System.out.println("1. Agregar libros");
                System.out.println("2. Editar libros");
                System.out.println("3. Vender libros");
                System.out.println("4. Eliminar libros");
                System.out.println("4. Regresar al menu anterior");
                opc2=entrada.nextInt();
                entrada.nextLine();
                switch (opc2) {
                    case 1:
                        //codigos para solicitar los datos del nuevo libro
                        System.out.print("ingresa el titulo del libro");
                        readTitulo=entrada.nextLine();
                        System.out.println("ingresa el autor del libro");
                        readAutor=entrada.nextLine();
                        System.out.println("ingresa la editorial del libro");
                        readEditorial=entrada.nextLine();
                        System.out.print("ingresa el precio del libro");
                        readPrecio=entrada.nextFloat();
                        entrada.nextLine();
                        System.out.print("ingresa la fecha de publicacion (dd/mm/aa):  ");
                        readFPub=entrada.nextLine();
                        libros.add(new Libro(readTitulo, readAutor, readEditorial, readPrecio, readFPub));
                        opc2=0;
                        break;
                        case 2:
                                for (int i=0; i<libros.size(); i++){
                                    System.out.println(i+1+": ");
                                libros.get(i).infoLibro();
                                System.out.println("********************\n");
                                }
                                System.out.print("Ingresa el numero del libro que desea editar: ");
                                 numLib=entrada.nextInt()-1;
                                entrada.nextLine();
                                libros.get(numLib).infoLibro();
                                System.out.print("\nIngresa el numero del dato que quieres modificar de este libro: ");
                                int datoMod=entrada.nextInt();
                                entrada.nextLine();
                                switch (datoMod) {
                                    case 1:
                                        System.out.print("Ingresa el nuevo titulo");
                                        readTitulo=entrada.nextLine();
                                        libros.get(numLib).setTitulo(readTitulo);
                                        break;
                                         case 2:
                                        System.out.print("Ingresa el nuevo autor");
                                        readAutor=entrada.nextLine();
                                        libros.get(numLib-1).setAutor(readAutor);
                                        break;
                                          case 3:
                                        System.out.print("Ingresa la nueva editorial");
                                        readEditorial=entrada.nextLine();
                                        libros.get(numLib-1).setEditorial(readEditorial);
                                        break;
                                           case 4:
                                             System.out.print("Ingresa la nueva fecha de publicacion en formato dd/mm/aaaa: ");
                                        readFPub=entrada.nextLine();
                                        libros.get(numLib-1).setFPub(readFPub);
                                        break;
                                          case 5:
                                       System.out.print("Ingresa el nuevo precio: ");
                                        readPrecio=entrada.nextFloat();
                                        libros.get(numLib-1).setPrecio(readPrecio);
                                        break;
                                
                                    default:
                                        break;
                                }

                            opc2=0;
                            break;
                        case 3:
                            for (int i=0; i<libros.size(); i++){
                                libros.get(i).infoLibro();
                                System.out.println("********************\n");

                            }
                            opc2=0;
                            break;
                        case 4:
                             for (int i=0; i<libros.size(); i++){
                                    System.out.println(i+1+": ");
                                libros.get(i).infoLibro();
                                System.out.println("********************\n");
                                }
                                while(confirm.toUpperCase()=="s"){
                                System.out.print("Ingresa el numero del libro que desea eliminar: ");
                                 numLib=entrada.nextInt()-1;
                                entrada.nextLine();
                                libros.get(numLib).infoLibro();
                                System.out.print("\n¿estas seguro que es el libro que deseas eliminar? s/n: ");
                               confirm=entrada.nextLine();
                            if("s"==confirm.toUpperCase()){
                                libros.remove(numLib);
                                System.out.println("¿desea eliminar otro libro? s/n");
                                confirm=entrada.nextLine();
                            }else{
                                System.out.println("desea eligir otro libro?"s/n);
                                 confirm=entrada.nextLine();
                            }
                            }
                            break; 
                
                    default:
                        break;
                }
                }
                break;

                case 2:
                    while (opc2!=5) {
                System.out.println("Administrador de libros");
                System.out.println("Escribe el numero de lo que quieras hacer");
                System.out.println("1. Agregar autores");
                System.out.println("2. Editar autores");
                System.out.println("3. Consultar autores");
                System.out.println("4. Eliminar autores");
                System.out.println("5. Regresar al menu anterior");
                opc2=entrada.nextInt();
                entrada.nextLine();
                switch (opc2) {
                    case 1:
                        autor.agregarrAutor();
                          opc2=0;
                        break;
                        case 2:
                            autor.editarAutor();
                              opc2=0;
                            break;
                                
                        case 3:
                            autor.infoAutores();
                              opc2=0;
                            break;
                        case 4: 
                            autor.eliminarAutor();
                              opc2=0;
                            break;
                
                    default:
                        break;

                    }
                }
                    break; 

                    case 3:
                           while (opc2!=5) {
                System.out.println("Administrador de libros");
                System.out.println("Escribe el numero de lo que quieras hacer");
                System.out.println("1. Agregar editoriales");
                System.out.println("2. Editar editoriales");
                System.out.println("4. Consultar editoriales");
                System.out.println("3. Eliminar editoriales");
                System.out.println("5. Regresar al menu anterior");
                opc2=entrada.nextInt();
                entrada.nextLine();
                 switch (opc2) {
                    case 1:
                        editorial.agregarEditorial();
                          opc2=0;
                        break;
                        case 2:
                            editorial.editarEditorial();
                              opc2=0;
                            break;

                        case 3:
                            editorial.infoEditorial();
                              opc2=0;
                            break; 

                        case 4:
                            editorial.eliminarEditorial();
                              opc2=0;
                            break;
                
                    default:
                        break;
                
                    }
                }
                    break;
                    case 4:
                        break;

                    

                
            
        }
        opc=0;
        opc2=0; 
    }
}
//cargar inventario
/*public void cargarInventario(){
    libros.add(new Libro("Querido John", "Nicolas Spark", "RG Editorial", 499.99f, "07/08/2012"));
    libros.add(new Libro("The last crypt", "Fernando Gamboa", "FG Editorial", 699.99f, "07/01/2010"));
    libros.add(new Libro("Padre rico, Padre pobre", "Robert Kiyosaki", "RK Editorial", 459.99f, "07/01/2005"));
    libros.add(new Libro("Los fuera de serie", "Malcom Gadwell", "MG Editorial", 500f, "01/01/1990"));


}*/
}