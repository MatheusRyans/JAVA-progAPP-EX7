public class Main {
    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("João Silva", 3);

        double[] notasEntrada = {8.5, 11.0, 6.5};
        aluno1.setNotas(notasEntrada);

        double mediaFinal = aluno1.calcularMedia();

        aluno1.resultado(mediaFinal);
    }
}