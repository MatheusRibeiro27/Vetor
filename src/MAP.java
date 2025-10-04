import java.util.Scanner;

public class MAP {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos elementos vai ter o vetor?: ");
        int n = sc.nextInt();
        double[] valores = new double[n];



        double somaDosValores = 0.0;

        for (int i=0; i<n; i++){
            System.out.print("Digite um numero: ");
            valores[i] = sc.nextDouble();
        }

        for (int i=0; i<n; i++){
            somaDosValores = somaDosValores + valores[i];

        }

       double map = somaDosValores / n;
        System.out.printf("Esse é o valor da media: %.3f " , map );
        System.out.println();
        System.out.printf("Esses valores está abaixo da media: ");
        for (int i=0; i<n; i++){
            if (valores[i] <= map ){
                System.out.printf(" %.1f " , valores[i] );


            }
        }



     sc.close();
    }
}
