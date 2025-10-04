public class Colaborador {
    protected String nome;
    protected float salario;
    protected int matricula;

    public Colaborador(String nome, float salario, int matricula) {
        this.nome = nome;
        this.salario = salario;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public float getSalario() {
        return salario;
    }

    public int getMatricula() {
        return matricula;
    }

    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário base: " + salario);
    }
}
