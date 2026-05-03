import java.util.Scanner;

public class conjectura_de_collatz {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Digite um número inteiro positivo: ");
            long n = sc.nextLong();

            if (n <= 0) {
                System.out.println("Por favor, digite um número inteiro positivo.");
                return;
            }

            int passos = 0;

            while (n != 1) {
                if (n % 2 == 0) {
                    n = n / 2;
                } else {
                    n = 3 * n + 1;
                }
                passos++;
            }

            System.out.println("Número de passos até chegar em 1: " + passos);

            sc.close();
        }
    }
