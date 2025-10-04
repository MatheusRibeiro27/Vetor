import java.util.Scanner;

public class ptvet {

    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int [] vect = new int[n];



            for (int i=0; i< vect.length; i++ ){
                System.out.println("Digite um numero: ");
                vect[i] = sc.nextInt();

            }

        System.out.println("Numero negativos: ");

            for (int i=0; i< vect.length; i++ ){
                if (vect[i] < 0 ) {
                    System.out.printf("%d\n", vect[i] );

                }
            }















            sc.close();
    }
}
