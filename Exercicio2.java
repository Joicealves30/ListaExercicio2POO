import java.util.*;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
            soma += numeros[i];
        }

        double media = (double) soma / numeros.length;
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);

        sc.close();
    }
}