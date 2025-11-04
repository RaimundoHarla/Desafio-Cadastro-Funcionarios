public class Analista extends Funcionario {

    public Analista(String nome, double salarioBase) {
        super(nome, salarioBase, Cargo.ANALISTA);
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() * 1.10; // bônus de 10%
    }
}
