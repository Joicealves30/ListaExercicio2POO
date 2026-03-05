import java.util.*;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int sorteado = rand.nextInt(10) + 1;
        System.out.print("Digite um número entre 1 e 10: ");
        int num = sc.nextInt();

        if (num == sorteado) {
            System.out.println("Você acertou!");
        } else {
            System.out.println("Você errou!");
        }
        System.out.println("Número sorteado: " + sorteado);

        sc.close();
    }
}