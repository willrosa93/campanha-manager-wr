public class Condicionais {
    public static void main(String[] args) {
        double budget = 5000.0;
// if: executa o bloco SE a condição for true
        if (budget >= 10000) {
            System.out.println("Campanha Premium");
        } else if (budget >= 1000) { // senão, testa outra condição
            System.out.println("Campanha Standard");
        } else { // se nenhuma condição for true
            System.out.println("Campanha Basic");
        }
// Operador ternário: condição ? valor_se_true : valor_se_false
        String status = budget > 0 ? "Ativa" : "Inativa";
        System.out.println(status); // Ativa
    }
}