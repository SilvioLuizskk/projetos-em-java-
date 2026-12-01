/*
Escreva um código onde o usuário entra com um número e seja gerada a tabuada de 1 até 10 desse número;
*/

import java.util.Scanner;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();


        System.out.println("\n--- Tabuada do " + numero + " ---");


        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }


        scanner.close();
    }


/*Escreva um código onde o usuário entra com sua altura e peso, seja feito o calculo do seu IMC(IMC = peso/(altura * altura)) e seja exibida a mensagem de acordo com o resultado:

Se for menor ou igual a 18,5 "Abaixo do peso";
se for entre 18,6 e 24,9 "Peso ideal";
Se for entre 25,0 e 29,9 "Levemente acima do peso";
Se for entre 30,0 e 34,9 "Obesidade Grau I";
Se for entre 35,0 e 39,9 "Obesidade Grau II (Severa)";
Se for maior ou igual a 40,0 "Obesidade III (Mórbida)";


import java.util.Scanner;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Recebe o peso
        System.out.print("Digite o seu peso em kg (ex: 70.5): ");
        double peso = scanner.nextDouble();

        // 2. Recebe a altura
        System.out.print("Digite a sua altura em metros (ex: 1.75): ");
        double altura = scanner.nextDouble();

        // 3. Calcula o IMC
        double imc = peso / (altura * altura);

        // 4. Exibe o valor do IMC calculado (com 2 casas decimais)
        System.out.printf("\nSeu IMC é: %.2f\n", imc);
        System.out.print("Classificação: ");

        // 5. Verifica as faixas e exibe a mensagem correspondente
        if (imc <= 18.5) {
            System.out.println("Abaixo do peso");
        } else if (imc >= 18.6 && imc <= 24.9) {
            System.out.println("Peso ideal");
        } else if (imc >= 25.0 && imc <= 29.9) {
            System.out.println("Levemente acima do peso");
        } else if (imc >= 30.0 && imc <= 34.9) {
            System.out.println("Obesidade Grau I");
        } else if (imc >= 35.0 && imc <= 39.9) {
            System.out.println("Obesidade Grau II (Severa)");
        } else {
            System.out.println("Obesidade III (Mórbida)");
        }

        // Fecha o scanner
        scanner.close();
    }

*/

//Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares (de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e em ordem decrescente;

/*

import java.util.Scanner;


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Digite o primeiro número (menor): ");
        int inicio = scanner.nextInt();


        int fim;
        do {
            System.out.print("Digite o segundo número (deve ser MAIOR que o primeiro): ");
            fim = scanner.nextInt();
            if (fim <= inicio) {
                System.out.println("O segundo número precisa ser maior! Tente novamente.");
            }
        } while (fim <= inicio);


        scanner.nextLine();


        String escolha;
        while (true) {
            System.out.print("Deseja ver os números 'par' ou 'impar'? ");
            escolha = scanner.nextLine().trim().toLowerCase();

            if (escolha.equals("par") || escolha.equals("impar")) {
                break;
            }
            System.out.println("Opção inválida! Digite apenas 'par' ou 'impar'.");
        }


        System.out.println("\n--- Números " + escolha + "s entre " + fim + " e " + inicio + " (Ordem Decrescente) ---");

        for (int i = fim; i >= inicio; i--) {
            boolean ehPar = (i % 2 == 0);

            if (escolha.equals("par") && ehPar) {
                System.out.println(i);
            } else if (escolha.equals("impar") && !ehPar) {
                System.out.println(i);
            }
        }

        scanner.close();
    }
*/




/*Escreva um código onde o usuário informa um número inicial, posteriormente irá informar outros N números, a execução do código irá continuar até que o número informado dividido pelo primeiro número tenha resto diferente de 0 na divisão, números menores que o primeiro número devem ser ignorados*/

/*
import java.util.Scanner;


public class Main {

    static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("informe um numero");
        var number = scanner.nextInt();
        var keepVerify = true;
        while (keepVerify) {
            System.out.println("informe o numero para a verificaçao");
            var toVerify = scanner.nextInt();
            if (toVerify < number) {
                System.out.println(number);
            }
            var result = toVerify % number;
            keepVerify = result == 0;
            System.out.printf("%s %% %s= %s", toVerify, number, result);
        }


    }
}
     */
