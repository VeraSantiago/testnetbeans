
package ejercicio3;

import java.util.Scanner;

public class ejercicio3 {
       public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        
    try{
        System.out.print("Ingrese un numero entero para dividir 1/2: ");
        String strnum1 = scanner.nextLine();
        System.out.print("Ingrese un numero entero para dividir 2/2: ");
        String strnum2 = scanner.nextLine();
        
        int num1 = Integer.parseInt(strnum1);
        int num2 = Integer.parseInt(strnum2);
        
        int resultado = num1 / num2;
        
        System.out.println("El resultado es: " + resultado);
    } catch (NumberFormatException e){
        System.err.println("Error, los valores no son numeros");
    } catch (ArithmeticException e) {
        System.err.println("Error: no es posible dividir por 0");
   
   } finally {
        scanner.close();
        
    }
    } 
}
