
package ejercicio4;

public class ejercicio4 {
    public static void main(String[] args) {
       String cadena = "1234rt";
        try{
            int num = Integer.parseInt(cadena);  
        } catch(NumberFormatException e){
            System.err.println("ERROR!!! No es posible hacer esto");
        }
    }
}
