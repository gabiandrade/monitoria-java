package aula;

import java.util.ArrayList;
import java.util.List;

public class Professora extends Pessoa implements GerenciarMonitoria {


    private List<String> monitorias = new ArrayList<>();

    public Professora(String nome, String curso, String email) {
        super(nome, curso, email);
    }

    @Override
    public void apresentar() {
        System.out.printf("Oi, Eu sou a professora %s e estou na monitoria de %s", getNome(), getCurso());
    }

    @Override
    public void criarMonitoria(String nomeCurso) {
        monitorias.add(nomeCurso);
        System.out.println("Monitoria criada com sucesso!");
    }

    @Override
    public void listarMonitorias() {
        for(String monitoria : monitorias) {
            System.out.println(monitoria);
        }
    }

    @Override
    public void atualizarMonitoria(int index, String novoNome) {

    }

    @Override
    public void excluirMonitoria(String nomeCurso) {
        monitorias.remove(nomeCurso);
        System.out.println("Monitoria removida com sucesso!");
    }

    @Override
    public String monitoria() {
        return "";
    }
}
