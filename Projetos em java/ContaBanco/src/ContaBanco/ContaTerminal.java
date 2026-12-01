import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {
        // Usa ponto como separador decimal (ex: 237.48)
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Por favor, digite o número da Agência !");
        String agencia = scanner.nextLine().trim();

        System.out.println("Por favor, digite o número da Conta !");
        int numero = scanner.nextInt();
        scanner.nextLine(); // consome a quebra de linha pendente após nextInt()

        System.out.println("Por favor, digite o Nome do Cliente !");
        String nomeCliente = scanner.nextLine().trim();

        System.out.println("Por favor, digite o Saldo inicial !");
        double saldo = scanner.nextDouble();

        String mensagem = "Olá "
                .concat(nomeCliente)
                .concat(", obrigado por criar uma conta em nosso banco, sua agência é ")
                .concat(agencia)
                .concat(", conta ")
                .concat(String.valueOf(numero))
                .concat(" e seu saldo ")
                .concat(String.valueOf(saldo))
                .concat(" já está disponível para saque.");

        System.out.println();
        System.out.println(mensagem);

        scanner.close();
    }
}