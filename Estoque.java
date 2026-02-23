public class Estoque {
    private String produto;
    private int[] quantidades;

    public Estoque() {
        this.produto = "Produto Desconhecido";
        this.quantidades = new int[5];
    }

    public Estoque(String produto, int[] quantidades) {
        this.produto = (produto == null) ? "Produto Desconhecido" : produto;
        if (quantidades == null) this.quantidades = new int[5];
        else this.quantidades = quantidades;
    }

    public void imprimirEstoque() {
        System.out.println("Produto: " + produto);
        System.out.println("Lotes:");
        for (int i = 0; i < quantidades.length; i++) {
            System.out.println((i + 1) + ". " + quantidades[i]);
        }
    }

    public int calcularTotalEstoque() {
        int total = 0;
        for (int q : quantidades) total += q;
        return total;
    }

    public boolean verificarDisponibilidade(int minimo) {
        for (int q : quantidades) {
            if (q > minimo) return true;
        }
        return false;
    }
}
