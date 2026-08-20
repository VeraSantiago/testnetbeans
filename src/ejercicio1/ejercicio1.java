
package ejercicio1;

public class ejercicio1 {

    public static void main(String[] args) {
        
        String cadena = null;
        try {
             int longitud = cadena.length();
             System.out.println(longitud);
        }catch(NullPointerException e){
            System.err.println("Error encontrado!!");
            System.err.print("Detalle: "+ e.getMessage());
        }    
    }
    }