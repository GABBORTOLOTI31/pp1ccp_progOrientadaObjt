public class TesteAcademico {

    public static void main(String[] args) {

        // Criando alunos
        Aluno a1 = new Aluno(1, "João",222);
        Aluno a2 = new Aluno(2, "Maria",333);

        // Criando disciplina
        Disciplina d = new Disciplina(10, "Programação Orientada a Objetos", "Professor Carlos");

        // AGREGAÇÃO matricular alunos
        d.matricularAluno(a1);
        d.matricularAluno(a2);

        // COMPOSIÇÃO criar avaliação dentro da disciplina
        d.criarAvaliacao(1, "Prova Semestral");

        //COMPOSIÇÃO adicionar questões na avaliação
        Avaliacao av = d.getAvaliacoes().get(0);

        av.adicionarQuestao(1, "O que é encapsulamento?", 2.0f);
        av.adicionarQuestao(2, "Explique herança em Java.", 3.0f);
        av.adicionarQuestao(3, "Diferença entre classe e objeto.", 5.0f);

        // 6imprimir toda a estrutura
        System.out.println(d.toString());

    }

}