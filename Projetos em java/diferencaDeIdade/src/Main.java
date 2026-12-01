import java.util.Scanner;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o nome da 1ª pessoa: ");
        String nome1 = scanner.nextLine();
        System.out.print("Digite a idade de " + nome1 + ": ");
        int idade1 = scanner.nextInt();

        scanner.nextLine();


        System.out.print("Digite o nome da 2ª pessoa: ");
        String nome2 = scanner.nextLine();
        System.out.print("Digite a idade de " + nome2 + ": ");
        int idade2 = scanner.nextInt();


        int diferenca = Math.abs(idade1 - idade2);


        System.out.println("\n--- Resultado ---");
        System.out.println(nome1 + " tem " + idade1 + " anos.");
        System.out.println(nome2 + " tem " + idade2 + " anos.");
        System.out.println("A diferença de idade entre " + nome1 + " e " + nome2 + " é de " + diferenca + " anos.");

        scanner.close();
    }
