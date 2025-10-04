import java.util.Scanner;

public class SomaEmedia {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos numeros você vai digitar: ");


        double n = sc.nextDouble();
        double[] vect = new double[(int) n];

        for (int i=0; i<n; i++ ){
            System.out.print("Digite um Numero: ");
            vect[i] = sc.nextDouble();

        }
        double sum = 0.0;
        for (int i=0; i<n; i++){
            sum += vect[i];


        }

        double avg = sum / n;
        System.out.println("Esses foram os numeros digitados: "  );

        for (int i=0; i<n; i++){
            System.out.printf("%.1f ", vect[i]);
        }
        System.out.println();

        System.out.println("Esse é o valor da soma: " + sum );
        System.out.println("Esse é o valor da media: "+ avg );




     sc.close();
    }
}