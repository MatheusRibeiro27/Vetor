import java.util.Scanner;

public class Lista {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos itens tem na sua lista de presente? ");

        int n = sc.nextInt();
        double[] valor = new double[n];
        String[] nome = new String[n];

        for (int i=0; i<n; i++) {
            System.out.printf("Digite somente o nome do presente:  ");
            nome[i] = sc.next();
            System.out.print("Digite somente o valor do presente: ");
            valor[i] = sc.nextDouble();
        }
        double sum = 0.0;
        for (int i=0; i<n; i++){
            sum += valor[i];
        }

        double med = sum / n;

        System.out.println("Esse é a soma da lista: " + sum );
        System.out.println("Essa é media dos valores: " + med );






        sc.close();

    }
}
