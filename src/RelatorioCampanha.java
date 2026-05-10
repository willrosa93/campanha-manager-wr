public class RelatorioCampanha implements Exportavel, Auditavel {
    private String dados;

    public RelatorioCampanha(String dados) { this.dados = dados; }

    @Override
    public String exportar() { return "CSV: " + dados; }

    @Override
    public void registrarAcesso(String usuario) { System.out.println("Acesso: " + usuario); }
}
