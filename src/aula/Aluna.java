package aula;

public class Aluna extends Pessoa {

    private String matricula;

    public Aluna(String nome, String curso, String email, String matricula) {
        super(nome, curso, email);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public void apresentar() {
        System.out.printf("Oi, Eu sou a aluna %s e estou na monitoria de %s", getNome(), getCurso());
    }
}
