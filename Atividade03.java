/**
 * UC12 - Aula 08: Operadores e Expressões em Java
 * Atividade 03 - Liberação de Benefício
 * Autor: Vitor Matheus Menezes de Araújo | Turma: 14330
 */
public class Atividade03 {
    public static void main(String[] args) {
        boolean clienteAtivo = true;
        double valorCompra = 1250.00;

        boolean beneficioLiberado = clienteAtivo && (valorCompra > 1000.00);

        System.out.println("=== Atividade 03 - Liberação de Benefício ===");
        System.out.println("Cliente ativo: " + clienteAtivo);
        System.out.println("Valor da compra: R$ " + valorCompra);
        System.out.println("Benefício liberado: " + beneficioLiberado);
    }
}
