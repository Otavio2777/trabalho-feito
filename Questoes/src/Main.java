import java.util.Random;
import java.util.Scanner;
import java.util.random.RandomGenerator;

public class Main {

    public static void maiorNotas() {
        double[] notas = new double[10]; // Armazenando.
        double maior = Integer.MIN_VALUE;

        Scanner in = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            double nota = in.nextDouble();
            notas[i] = nota;
            if(maior < nota) {
                maior = nota;
            }
        }

        System.out.println("A maior nota é: " + maior);
    }

    public static void exibirPares() {
        int[] inteiros = new int[10];

        var gen = Random.from(RandomGenerator.getDefault());

        for (int i = 0; i < 10; i++) {
            inteiros[i] = Math.abs(gen.nextInt() % 100);
        }

        System.out.println("---- Inteiros Pares----");
        for (int i = 0; i < 10; i++) {
            if(inteiros[i] % 2 == 0) {
                System.out.print(inteiros[i]);
            }
        }
    }

    public static void main(String[] args) {
        exibirPares();
    }
}
