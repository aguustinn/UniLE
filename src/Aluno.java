public class Aluno {

    private String nome;
    private Disciplina[] disciplinas;

    public Aluno(String nome, Disciplina[] disciplinas) {
        this.nome = nome;
        this.disciplinas = disciplinas;
    }

    public boolean aprovado() {

        for (int i = 0; i < disciplinas.length; i++) {

            if (!disciplinas[i].aprovado()) {
                return false;
            }
        }

        return true;
    }

    public String getNome() {
        return nome;
    }
}