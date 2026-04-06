public class Calculadora {
    public static void main(String[] args) {
        double salarioBruto = 3500.00;
        double descontoInss = salarioBruto * 0.11; // 11% de desconto
        double salarioLiquido = salarioBruto - descontoInss;

        System.out.println("--- 💰 FOLHA DE PAGAMENTO ---");
        System.out.println("Salário Bruto: R$ " + salarioBruto);
        System.out.println("Desconto INSS: R$ " + descontoInss);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);
        System.out.println("-----------------------------");
    }
}
