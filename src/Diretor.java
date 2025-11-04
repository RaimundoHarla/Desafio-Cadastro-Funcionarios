public class Diretor extends Funcionario {

    public Diretor(String nome, double salarioBase) {
        super(nome, salarioBase, Cargo.DIRETOR);
    }

    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() * 1.30; // bônus de 30%
    }
}
