import java.util.Scanner;

public class Exercicio31 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Introduza o primeiro número: ");
            int a = sc.nextInt();

            System.out.print("Introduza o segundo número: ");
            int b = sc.nextInt();

            int resultado = a / b;
            System.out.println("Resultado: " + resultado);

        } catch (ArithmeticException e) {
            System.out.println("Erro: Não é possível dividir por zero.");
        } catch (Exception e) {
            System.out.println("Erro: Valor inválido.");
        }
    }
}
