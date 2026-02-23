public class Biblioteca {
    private String nome;
    private String[] livros;

    public Biblioteca() {
        this.nome = "Biblioteca Desconhecida";
        this.livros = new String[10];
    }

    public Biblioteca(String nome, String[] livros) {
        this.nome = (nome == null) ? "Biblioteca Desconhecida" : nome;
        if (livros == null) this.livros = new String[10];
        else this.livros = livros;
    }

    public void imprimirLivros() {
        System.out.println("Biblioteca: " + nome);
        System.out.println("Livros:");
        for (int i = 0; i < livros.length; i++) {
            String l = livros[i];
            System.out.println((i + 1) + ". " + (l == null ? "<vazio>" : l));
        }
    }

    public int contarLivrosDisponiveis() {
        int count = 0;
        for (String l : livros) {
            if (l != null) count++;
        }
        return count;
    }

    public boolean verificarDisponibilidade(String nomeLivro) {
        if (nomeLivro == null) return false;
        for (String l : livros) {
            if (l != null && l.equalsIgnoreCase(nomeLivro)) return true;
        }
        return false;
    }
}
