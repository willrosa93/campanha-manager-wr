public class CampanhaCPM extends Campanha {
    public CampanhaCPM(String n, double b) { super(n, b); }
    @Override
    public double calcularCusto(int views) { return (views / 1000.0) * 15.0; }
}
