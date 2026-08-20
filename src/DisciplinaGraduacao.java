public class DisciplinaGraduacao implements Disciplina {

    private double[] notas;

    public DisciplinaGraduacao(double[] notas) {
        this.notas = notas;
    }

    private double calcularMedia() {

        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma = soma + notas[i];
        }

        return soma / notas.length;
    }

    @Override
    public boolean aprovado() {

        double media = calcularMedia();

        return media >= 7;
    }
}