import java.util.*;

public class Exercicio3 {
    public static void main(String[] args) {
        Random rand = new Random();

        int[] aleatorios = new int[10];
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        System.out.println("Números aleatórios:");
        for (int i = 0; i < aleatorios.length; i++) {
            aleatorios[i] = rand.nextInt(100) + 1;
            System.out.print(aleatorios[i] + " ");
            if (aleatorios[i] > maior) maior = aleatorios[i];
            if (aleatorios[i] < menor) menor = aleatorios[i];
        }

        System.out.println("\nMaior número: " + maior);
        System.out.println("Menor número: " + menor);
    }
}