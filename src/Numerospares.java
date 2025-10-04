import java.util.Scanner;

public class Numerospares {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos numeros você digitar?: ");

        int n = sc.nextInt();
        int cont = 0;
        int[] vetor = new int[n];

        for (int i=0; i<n; i++){
            System.out.print("Digte um numero: ");
            vetor[i] = sc.nextInt();



        }
        System.out.println("Esses numeros são pares: ");

           for (int i=0; i<n; i++){
               if (vetor[i] % 2 == 0){
                   System.out.printf("%d  " , vetor[i]);
                    cont ++;
                   System.out.println();





               }

           }


        System.out.println("Quantidade de pares = " + cont);














        sc.close();

    }
}
