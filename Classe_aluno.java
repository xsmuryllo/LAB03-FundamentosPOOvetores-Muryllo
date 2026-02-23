public class Classe_aluno {
    private String nome;
    private double[] notas;

    public Classe_aluno() {
        this.nome = "Desconhecido";
        this.notas = new double[4];
        for (int i = 0; i < this.notas.length; i++) {
            this.notas[i] = 0.0;
        }
    }

    public Classe_aluno(String nome, double n1, double n2, double n3, double n4) {
        this.nome = nome;
        this.notas = new double[] { n1, n2, n3, n4 };
    }

    public void imprimirInformacoes() {
        System.out.println("Nome: " + this.nome);
        System.out.print("Notas: ");
        for (int i = 0; i < this.notas.length; i++) {
            System.out.print(this.notas[i]);
            if (i < this.notas.length - 1) System.out.print(", ");
        }
        System.out.println();
    }

    public double calcularMedia() {
        double soma = 0.0;
        for (int i = 0; i < this.notas.length; i++) {
            soma += this.notas[i];
        }
        return soma / this.notas.length;
    }

    public boolean verificarNotaAprovacao(double valor) {
        for (double n : this.notas) {
            if (n < valor) return false;
        }
        return true;
    }
}
