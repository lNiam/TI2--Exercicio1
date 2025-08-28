import java.util.Scanner;

public class SomaDoisNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicita o primeiro número
        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = sc.nextInt();

        // Solicita o segundo número
        System.out.print("Digite o segundo número inteiro: ");
        int num2 = sc.nextInt();

        // Soma os números
        int soma = num1 + num2;

        // Exibe o resultado
        System.out.println("A soma de " + num1 + " e " + num2 + " é: " + soma);

        sc.close();
    }
}
