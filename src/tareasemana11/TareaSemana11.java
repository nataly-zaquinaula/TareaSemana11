/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana11;
/**
 *
 * @author USER
 */
import java.util.Scanner;
public class TareaSemana11 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
          int[][] matriz = new int[5][5];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese el valor para la posición [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nMatriz ingresada:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    

        
for (int a = 0; a < 5 ; a++){
for (int b = 0 ; b < 5 ; b++){
for (int c = 0 ; c < 5 ; c++ ){
for (int d = 0 ; d < 5 ; d++){
if (matriz [a][b]<matriz [c][d]){
int auxiliar = matriz [a][b];
matriz [a][b] = matriz [c][d];
matriz [c][d]= auxiliar;


}
}
}
}
}
        System.out.println();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(matriz[i][j] + " "); 
            }
            
            System.out.println();
        }
        }
    }
    

        
     
    

    
    

