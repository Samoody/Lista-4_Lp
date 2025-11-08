import java.util.InputMismatchException;
import java.util.Scanner;

// =============================================================
// Exercícios de Exceções em Java (1 a 6)
// =============================================================
public class ExerciciosExcecoes {

    // --------------------- MAIN ---------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n=== MENU DE EXERCÍCIOS ===");
            System.out.println("1. Divisão com tratamento de divisão por zero");
            System.out.println("2. Tratamento de entrada inválida (não numérica)");
            System.out.println("3. Acesso a índice fora do limite de um array");
            System.out.println("4. Exceção personalizada (IdadeInvalidaException)");
            System.out.println("5. Raiz quadrada com IllegalArgumentException");
            System.out.println("6. Múltiplas exceções (divisão + array)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = sc.nextInt();
                System.out.println();

                switch (opcao) {
                    case 1 -> exercicio1();
                    case 2 -> exercicio2();
                    case 3 -> exercicio3();
                    case 4 -> exercicio4();
                    case 5 -> exercicio5();
                    case 6 -> exercicio6();
                    case 0 -> System.out.println("Encerrando o programa...");
                    default -> System.out.println("Opção inválida! Tente novamente.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Erro: você deve digitar um número!");
                sc.nextLine(); // limpa o buffer
            }

        } while (opcao != 0);

        sc.close();
    }

    // --------------------- EXERCÍCIO 1 ---------------------
    public static void exercicio1() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Digite o primeiro número inteiro: ");
            int a = sc.nextInt();
            System.out.print("Digite o segundo número inteiro: ");
            int b = sc.nextInt();

            int resultado = a / b;
            System.out.println("Resultado da divisão: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: divisão por zero não é permitida!");
        } catch (InputMismatchException e) {
            System.out.println("Erro: entrada inválida! Digite apenas números inteiros.");
        }
    }

    // --------------------- EXERCÍCIO 2 ---------------------
    public static void exercicio2() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Digite um número: ");
            int numero = sc.nextInt();
            System.out.println("Você digitou: " + numero);
        } catch (InputMismatchException e) {
            System.out.println("Erro: você deve digitar um número inteiro!");
        }
    }

    // --------------------- EXERCÍCIO 3 ---------------------
    public static void exercicio3() {
        int[] numeros = {10, 20, 30};
        try {
            System.out.println("Tentando acessar o índice 5...");
            System.out.println(numeros[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice fora dos limites do array!");
        }
    }

    // --------------------- EXERCÍCIO 4 ---------------------
    public static void exercicio4() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Digite sua idade: ");
            int idade = sc.nextInt();
            verificarIdade(idade);
            System.out.println("Idade válida: " + idade);
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite apenas números inteiros!");
        }
    }

    public static void verificarIdade(int idade) throws IdadeInvalidaException {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("Idade deve estar entre 0 e 150 anos.");
        }
    }

    // Classe interna da exceção personalizada
    static class IdadeInvalidaException extends Exception {
        public IdadeInvalidaException(String mensagem) {
            super(mensagem);
        }
    }

    // --------------------- EXERCÍCIO 5 ---------------------
    public static void exercicio5() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Digite um número: ");
            double numero = sc.nextDouble();
            double resultado = calcularRaiz(numero);
            System.out.println("Raiz quadrada: " + resultado);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite um número válido!");
        }
    }

    public static double calcularRaiz(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("Não é possível calcular raiz de número negativo.");
        }
        return Math.sqrt(n);
    }

    // --------------------- EXERCÍCIO 6 ---------------------
    public static void exercicio6() {
        try {
            int a = 10, b = 0;
            int[] vetor = {1, 2, 3};

            // Tentativa de divisão por zero
            int resultado = a / b;

            // Tentativa de acessar índice inválido
            System.out.println(vetor[5]);

        } catch (ArithmeticException e) {
            System.out.println("Erro de divisão: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro de índice: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        } finally {
            System.out.println("Bloco 'finally' executado.");
        }
    }
}
