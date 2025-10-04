
import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos Numeros você quer digitar? ");

        int n = sc.nextInt();
        int posicao;
        double maior ;
        double[] vetores = new double[n];

        for (int i=0; i<n; i++){
            System.out.print("Digite um numero: " );
            vetores[i] = sc.nextDouble();
        }

         maior = vetores[0];
        posicao = 0;
        for (int i=0; i<n; i++){
            if (vetores[i] > maior  ){
                maior = vetores[i];
                posicao = i;

            }
        }
        System.out.printf("Esse é o maior valor: %.1f  ", maior );
        System.out.printf("Posição do maior valor: %d\n ", posicao );











        sc.close();

    }
}
