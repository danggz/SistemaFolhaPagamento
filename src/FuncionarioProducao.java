public class FuncionarioProducao extends Funcionario {

    private double valorPorPeca;
    private int quantidade;

    public FuncionarioProducao(int registro, String nome, double valorPorPeca, int quantidade) {
        super(registro, nome);
        this.valorPorPeca = valorPorPeca;
        this.quantidade = quantidade;
    }

    @Override
    public double calcularSalario() {
        double bonus = valorPorPeca * quantidade;
        return SALARIO + bonus;
    }
}