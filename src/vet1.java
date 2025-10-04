import Poduct.entites;

import java.util.Scanner;

public class vet1 {
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            entites[] vect = new entites[n];

            for (int i=0; i<n; i++){
                sc.nextLine();
                String nome = sc.nextLine();
                double price = sc.nextDouble();
                vect[i] = new entites(nome, price);
            }
            double sum = 0.0;
            for (int i=0; i<n; i++){
                sum += vect[i].getPrice();
            }
            double med = sum / n;
        System.out.printf("Essa é a media R$ %.2f%n ", med  );










         sc.close();
    }
}
