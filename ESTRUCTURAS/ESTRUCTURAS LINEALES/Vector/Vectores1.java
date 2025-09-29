import java.util.Scanner;
public class Vectores1{
public static void main(String args[]){
Scanner cin = new Scanner(System.in);

 int i = 0;
 int longitud = 0;

 System.out.println("Ingrese la longitud del vector");
 longitud = cin.nextInt();

 int numeros[] = new int[longitud];

 for(i = 0; i < numeros.length; i++){
  System.out.println("Ingrese el dato " + i);
  numeros[i] = cin.nextInt(); 
  }

 for(i = 0; i < numeros.length; i++){
 System.out.print("[" + numeros[i] + "]");
  }

 }
}




