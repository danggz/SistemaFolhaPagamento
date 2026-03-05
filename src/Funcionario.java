public class Funcionario {
    protected int registro;
    protected String nome;
    protected static final double SALARIO = 2000.0;

    public Funcionario(int registro, String nome) {
        this.registro = registro;
        this.nome = nome;
    }

    public double calcularSalario() {
        return SALARIO;
    }

    public String toString() {
        return "Registro: " + registro +
                "Nome: " + nome +
                "Salário: R$ " + calcularSalario();
    }
}
