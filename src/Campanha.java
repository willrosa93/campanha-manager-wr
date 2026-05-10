public abstract class Campanha {
    protected String nome;
    protected double budget;
    public Campanha(String nome, double budget) {
        this.nome = nome; this.budget = budget;
    }
    public abstract double calcularCusto(int quantidade);
    public String getNome() { return nome; }
}
