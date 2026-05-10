public class Fundamentos {
    public static void exibirStatus(String nome, boolean ativa) {
        String st = ativa ? "ATIVA" : "INATIVA";
        System.out.println(nome + " → " + st);
    }
    public static double calcularCusto(int cliques, double precoPorClique) {
        return cliques * precoPorClique;
    }
    public static void main(String[] args) {
// if/else
        double budget = 5000.0;
        if (budget >= 10000) System.out.println("Premium");
        else if (budget >= 1000) System.out.println("Standard");
        else System.out.println("Basic");
// for-each
        String[] campanhas = {"Nike", "Coca-Cola", "Globo"};
        for (String c : campanhas) System.out.println("Campanha: " + c);
// métodos
        exibirStatus("Nike Verão", true);
        System.out.println("Custo: R$" + calcularCusto(500, 2.50));
    }
}