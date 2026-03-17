import java.util.ArrayList;

public class Avaliacao {

    private int id;
    private String nome;
    private ArrayList<Questao> questoes;

    public Avaliacao(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.questoes = new ArrayList<>();
    }

    public Avaliacao() {
        questoes = new ArrayList<>();
    }

    // método de composição
    public void adicionarQuestao(int num, String texto, float peso) {

        Questao a = new Questao(num, texto, peso);
        questoes.add(a);

    }

}