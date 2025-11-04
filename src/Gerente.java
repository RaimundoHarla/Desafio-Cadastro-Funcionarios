public class Gerente extends Funcionario {

    public Gerente(String nome, double salarioBase) {
        super(nome, salarioBase, Cargo.GERENTE);
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() * 1.20; // bônus de 20%
    }
}
