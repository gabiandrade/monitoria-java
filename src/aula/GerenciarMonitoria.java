package aula;

public interface GerenciarMonitoria {

   void criarMonitoria(String nomeCurso);
   void listarMonitorias();
   void atualizarMonitoria(int index, String novoNome);
   void excluirMonitoria(String novoNome);

   String monitoria();
}
