public class Aluno {
    private String nome;
    private double[] notas;

    public Aluno(String nome, int quantidadeNotas) {
        this.nome = nome;
        this.notas = new double[quantidadeNotas];
    }

    public void setNotas(double[] novasNotas) {
        for (int i = 0; i < novasNotas.length; i++) {
            if (novasNotas[i] < 0 || novasNotas[i] > 10) {
                System.out.println("Erro: A nota " + novasNotas[i] + " é inválida! (Deve ser entre 0 e 10)");
                this.notas[i] = 0;
            } else {
                this.notas[i] = novasNotas[i];
            }
        }
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        double media = soma / notas.length;

        System.out.println("\n--- Relatório do Aluno ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Quantidade de notas: " + notas.length);
        System.out.printf("Média: %.2f\n", media);

        return media;
    }

    public void resultado(double media) {
        if (media >= 7.0) {
            System.out.println("Status: APROVADO");
        } else {
            System.out.println("Status: REPROVADO");
        }
    }
}