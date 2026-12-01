import java.util.Scanner;


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o seu nome: ");
        String nome = scanner.nextLine();


        System.out.print("Você tem quantos anos (ex: 15): ");
        int anoNascimento = scanner.nextInt(); //


        System.out.println("\n--- Dados Informados ---");
        System.out.println("Olá, " + nome + "! Você tem " + anoNascimento +  " de idade.");


        scanner.close();
    }
