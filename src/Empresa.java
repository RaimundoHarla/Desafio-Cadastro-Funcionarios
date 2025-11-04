import java.util.ArrayList;
import java.util.List;

public class Empresa {

    private List<Funcionario> funcionarios;

    public Empresa() {
        this.funcionarios = new ArrayList<>();
    }

    public void adicionarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
        System.out.println("Funcionário adicionado: " + funcionario.getNome());
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }


    public void listarFuncionarios() {
        System.out.println("\nLista de Funcionários:");
        for (Funcionario f : funcionarios) {
            System.out.println("Nome: " + f.getNome()
                    + " | Cargo: " + f.getCargo()
                    + " | Salário Final: R$ " + f.calcularSalarioFinal());
        }
    }
}
