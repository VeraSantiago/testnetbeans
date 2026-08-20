
package ejercicio5;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Random random = new Random();
        int numsec = random.nextInt(500)+1;
        Scanner scanner = new Scanner(System.in);
        
        int intentos = 0;
        Boolean aciertos = false;
        
        System.out.println("Adivinanza!!");
        System.out.println("Adivina el numero entre el 1 y 500!!!");
        
        while(!aciertos){
            System.out.print("Ingrese un numero: ");
            intentos++;
            
            try{
                int intentousuario = scanner.nextInt();
                
                if(intentousuario == numsec){
                    aciertos = true;
                    System.out.println("Felicitaciones has acertado!!!");
                    System.out.println("Total de intentos: " + intentos);
 
                }else if(intentousuario < numsec){
                    System.out.println("El numero secreto es MAYOR que: " + intentos);
                }else {
                    System.out.println("El numero secreto en MENOR que: " + intentos);
                }
                } catch(InputMismatchException e){
                    System.err.println("ERROR!!! Lo ingresado no es correcto!");
                }
                }

        }
   
    }
