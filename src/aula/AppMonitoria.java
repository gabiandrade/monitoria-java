package aula;

public class AppMonitoria {

    public static void main(String[] args) {


        /*Aluna aluna = new Aluna();
        aluna.setNome("Samia");
        aluna.setCurso("Java");
        aluna.setEmail("samia@gmail.com");*/

        Aluna aluna = new Aluna("Samia", "Java", "samia@gmail.com", "123");
        aluna.apresentar();
        System.out.println();

        Professora professora = new Professora("Gabi", "Java", "");
        professora.apresentar();
        System.out.println();
        professora.criarMonitoria("Java");
    }
}
