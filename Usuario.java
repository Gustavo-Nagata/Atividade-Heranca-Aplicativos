import java.util.List;

public class Usuario extends Colaborador {

    public Usuario(String nome, float salario, int matricula) {
        super(nome, salario, matricula);
    }

    // Abre um chamado e adiciona à lista de chamados do sistema
    public void abrirChamado(String descricao, List<Chamado> listaChamados) {
        if (descricao == null || descricao.trim().isEmpty()) {
            System.out.println("Descrição inválida.");
            return;
        }
        Chamado c = new Chamado(descricao, this);
        listaChamados.add(c);
        System.out.println("Chamado criado com ID " + c.getId());
    }
}
