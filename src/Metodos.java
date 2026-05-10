public class Metodos {
    // Método sem retorno (void) — só executa e acaba
// static: pertence à classe, não a um objeto
    public static void exibirStatus(String nome, boolean ativa) {
        String st = ativa ? "ATIVA" : "INATIVA";
        System.out.println(nome + " → " + st);
    }
    // Método COM retorno — devolve um valor com return
    public static double calcularCusto(int cliques, double precoPorClique) {
        return cliques * precoPorClique; // devolve o resultado para quem chamou
    }
    public static void main(String[] args) {
        exibirStatus("Nike Verão", true); // chama o método
        exibirStatus("Coca Inverno", false);
        double custo = calcularCusto(500, 2.50); // guarda o retorno na variável
        System.out.println("Custo total: R$" + custo);
    }
}