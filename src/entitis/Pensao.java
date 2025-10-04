package entitis;

import java.util.Scanner;

public class Pensao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        entidades[] vetor = new entidades[10];
        System.out.print("Quantos quartos será alugado?: ");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++){
            System.out.println();
            System.out.println("Aluguel # " + i + ":" );
            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("E-mail:  ");
            String emial = sc.nextLine();
            System.out.print("Quarto: ");
            int quarto = sc.nextInt();
            vetor[quarto] = new entidades(nome, emial);
        }
        System.out.println();
        System.out.println("Quartos ocupados: ");
        for (int i=0; i<10; i++ ){
            if (vetor[i]  != null ){
                System.out.println(i +":" + vetor[i] );
            }
        }

     sc.close();
    }
}
