public class DisciplinaEspecializacao implements Disciplina {

    private String[] conceitos;

    public DisciplinaEspecializacao(String[] conceitos) {
        this.conceitos = conceitos;
    }

    @Override
    public boolean aprovado() {

        for (int i = 0; i < conceitos.length; i++) {

            if (conceitos[i].equalsIgnoreCase("D")) {
                return false;
            }
        }

        return true;
    }
}

