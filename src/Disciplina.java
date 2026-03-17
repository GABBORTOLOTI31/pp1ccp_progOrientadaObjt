import java.util.ArrayList;

public class Disciplina {

    private int id;
    private String nome;
    private String professor;

    // Agregação
    private ArrayList<Aluno> alunos;

    // Composição
    private ArrayList<Avaliacao> avaliacoes;

    public Disciplina(int id, String nome, String professor) {
        this.id = id;
        this.nome = nome;
        this.professor = professor;

        alunos = new ArrayList<>();
        avaliacoes = new ArrayList<>();
    }

    // AGREGAÇÃO
    // O aluno já existe e apenas é vinculado à disciplina
    public void matricularAluno(Aluno a) {
        alunos.add(a);
    }


    // COMPOSIÇÃO
    // A avaliação nasce dentro da disciplina
    public void criarAvaliacao(int id, String nome) {

        Avaliacao av = new Avaliacao(id, nome);
        avaliacoes.add(av);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    public ArrayList<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(ArrayList<Aluno> alunos) {
        this.alunos = alunos;
    }

    public ArrayList<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public void setAvaliacoes(ArrayList<Avaliacao> avaliacoes) {
        this.avaliacoes = avaliacoes;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", professor='" + professor + '\'' +
                ", alunos=" + alunos +
                ", avaliacoes=" + avaliacoes +
                '}';
    }
}