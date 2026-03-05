import java.util.*;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int segredo = rand.nextInt(100) + 1;
        ArrayList<Integer> tentativas = new ArrayList<>();
        int palpite;

        do {
            System.out.print("Tente adivinhar o número (1 a 100): ");
            palpite = sc.nextInt();
            tentativas.add(palpite);

            if (palpite < segredo) {
                System.out.println("O número é maior!");
            } else if (palpite > segredo) {
                System.out.println("O número é menor!");
            }
        } while (palpite != segredo);

        System.out.println("Parabéns, você acertou!");
        System.out.println("Quantidade de tentativas: " + tentativas.size());
        System.out.println("Tentativas feitas: " + tentativas);

        sc.close();
    }
}