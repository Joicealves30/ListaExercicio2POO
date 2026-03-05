import java.util.*;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();

        int entrada;
        do {
            System.out.print("Digite um número (0 para parar): ");
            entrada = sc.nextInt();
            if (entrada != 0) lista.add(entrada);
        } while (entrada != 0);

        int soma = 0;
        for (int n : lista) soma += n;
        double media = lista.isEmpty() ? 0 : (double) soma / lista.size();

        System.out.println("Quantidade de números digitados: " + lista.size());
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);

        sc.close();
    }
}