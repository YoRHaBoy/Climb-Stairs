import java.util.Scanner;

/**
 * Programa para calcular de quantas maneiras distintas é possível
 * subir uma escada de n degraus, podendo avançar 1 ou 2 degraus por vez.
 *
 * Técnica: recursividade com memoização.
 * Relação: F(n) = F(n - 1) + F(n - 2)
 */
public class Escadas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe o número de degraus (n): ");
        int n = scanner.nextInt();

        int[] memo = new int[n + 1];

        System.out.println("Maneiras distintas de subir: " + contarManeiras(n, memo));

        scanner.close();
    }

    /**
     * Conta as maneiras de chegar ao topo usando recursão com memoização.
     *
     * Casos base:
     * - n == 1: só existe 1 maneira (1 degrau)
     * - n == 2: existem 2 maneiras (1+1 ou 2)
     *
     * Caso recursivo:
     * - Para chegar ao degrau n, o último passo pode ser de 1 ou 2 degraus.
     *   Se foi de 1, faltava subir (n - 1); se foi de 2, faltava subir (n - 2).
     *   Por isso: F(n) = F(n - 1) + F(n - 2)
     */
    private static int contarManeiras(int n, int[] memo) {
        if (n == 1) {
            return 1;
        }
        if (n == 2) {
            return 2;
        }

        if (memo[n] != 0) {
            return memo[n];
        }

        memo[n] = contarManeiras(n - 1, memo) + contarManeiras(n - 2, memo);
        return memo[n];
    }
}
