import java.util.Scanner;

public class SomaDeVet {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos valores vai tar cada vetor?: ");

        int n = sc.nextInt();
        int [] vetores = new int[n];
        int [] vet = new  int[n];
        int [] c = new int[n];

        System.out.println("Digite os valores do vetor A: ");
        for (int i=0; i<n; i++){
            vetores[i] = sc.nextInt();

        }
        System.out.println("Digite os valores do vetor B:");
        for (int i=0; i<n; i++) {
            vet[i] = sc.nextInt();

        }


        for (int i=0; i<n; i++){
            c[i] = vetores[i] + vet[i];

        }
        System.out.println("Vetor resultante: ");

        for (int i=0; i<n; i++){
            System.out.printf("%d\n" , c[i] );
        }





















        sc.close();


    }
}
