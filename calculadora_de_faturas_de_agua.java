import java.util.Scanner;

public class calculadora_de_faturas_de_agua {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.print("Digite o consumo em m³ (0 para sair): ");
                double consumo = sc.nextDouble();

                // condição de parada
                if (consumo == 0) {
                    break;
                }

                double valor = 35.0;

                if (consumo > 15 && consumo <= 30) {
                    valor += (consumo - 15) * 4.50;
                } else if (consumo > 30) {
                    valor += (15 * 4.50); // de 15 até 30
                    valor += (consumo - 30) * 7.00;
                }

                System.out.printf("Valor da conta: R$ %.2f%n", valor);
            }

            sc.close();
        }
    }
