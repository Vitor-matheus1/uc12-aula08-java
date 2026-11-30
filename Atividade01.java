/**
 * UC12 - Aula 08: Operadores e Expressões em Java
 * Atividade 01 - Calculadora Simples
 * Autor: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Atividade01 {
    public static void main(String[] args) {
        int numero1 = 20;
        int numero2 = 4;

        int soma = numero1 + numero2;
        int subtracao = numero1 - numero2;
        int multiplicacao = numero1 * numero2;
        int divisao = numero1 / numero2;

        System.out.println("=== Atividade 01 - Calculadora Simples ===");
        System.out.println("Valores: " + numero1 + " e " + numero2);
        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);
        System.out.println("Divisão: " + divisao);
    }
}
