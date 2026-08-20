
package ejercicio2;

public class ejercicio2 extends Exception{
    public static void main(String[] args) {
       int[] arregloV = new int[5];
 
       try{
       int valor = arregloV [6];
       } catch(ArrayIndexOutOfBoundsException e){
           System.err.println("ERROR!!! Esto no es posible.");
       }
    }
}    