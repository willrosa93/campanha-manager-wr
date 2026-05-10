import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Dia 1 — variáveis e tipos
        int qtdCliques = 1500;
        double budget = 50000.99;
        String nomeCampanha = "Nike Verão 2026";
        boolean campanhaAtiva = true;
        System.out.println("Campanha: " + nomeCampanha);
        System.out.println("Budget: R$" + budget);
        System.out.println("Cliques: " + qtdCliques);
        System.out.println("Ativa: " + campanhaAtiva);

        // Dia 3 — polimorfismo em ação
        List<Campanha> campanhas = List.of(
            new CampanhaCPM("Nike", 50000),
            new CampanhaCPC("Coca", 30000)
        );
        campanhas.forEach(c ->
            System.out.println(c.getNome() + " → R$" + c.calcularCusto(10000))
        );
    }
}