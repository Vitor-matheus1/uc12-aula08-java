import java.util.Scanner;

/**
 * UC12 - Aula 08: Operadores e Expressões em Java
 * Desafio da Aula - Concessão de Desconto TechStore
 * Autor: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Desafio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Desafio TechStore - Concessão de Desconto ===");
        System.out.print("Informe o valor da compra (R$): ");
        double valorCompra = scanner.nextDouble();

        System.out.print("O cliente está ativo? (true/false): ");
        boolean clienteAtivo = scanner.nextBoolean();

        boolean valorSuperiorMil = valorCompra > 1000.00;
        boolean descontoAprovado = clienteAtivo && valorSuperiorMil;

        System.out.println("\n--- Resultado da Análise ---");
        System.out.println("Cliente ativo: " + clienteAtivo);
        System.out.println("Compra superior a R$ 1.000,00: " + valorSuperiorMil);
        System.out.println("Desconto especial aprovado: " + descontoAprovado);

        scanner.close();
    }
}
