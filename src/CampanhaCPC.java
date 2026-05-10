public class CampanhaCPC extends Campanha {
    public CampanhaCPC(String n, double b) { super(n, b); }
    @Override
    public double calcularCusto(int cliques) { return cliques * 2.50; }
}
