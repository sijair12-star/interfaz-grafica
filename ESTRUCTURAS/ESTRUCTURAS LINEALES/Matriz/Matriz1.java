import java.util.Scanner;
public class Matriz1{
public static void main(String args[]){
Scanner cin = new Scanner(System.in);

 int filas = 0;
 int columnas = 0;
 int contador = 0;
 int i = 0;
 int j = 0;


 System.out.println("Ingrse el numero de filas que desee tener");
  filas = cin.nextInt();
 System.out.println("Ingrse el numero de columnas que desee tener");
  columnas = cin.nextInt();
 System.out.println("Ingrse por cual numero desea comenzar el contador");
  contador = cin.nextInt();

 int numeros[][] = new int[filas][columnas];

  for(i = 0; i < filas; i++){

   for(j = 0; j < columnas; j++){
    numeros[i][j] = contador;
    contador++;
    
     System.out.print(numeros[i][j]);
    
   }

    System.out.println("");
  }

 }
}