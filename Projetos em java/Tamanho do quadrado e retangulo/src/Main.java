import java.util.Scanner;
/*
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o tamanho do lado do quadrado: ");
        double lado = scanner.nextDouble();


        double area = lado * lado;

        System.out.println("A área do quadrado é: " + area);

        scanner.close();
    }
*/
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o tamanho do base do retangulo: ");
        double base = scanner.nextDouble();
        System.out.print("Digite o tamanho do altura do retangulo: ");
        double altura = scanner.nextDouble();

        double area = base * altura;

        System.out.println("A área do retangulo é: " + area);

        scanner.close();
    }

