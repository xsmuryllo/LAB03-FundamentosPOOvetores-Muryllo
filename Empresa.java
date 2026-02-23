public class Empresa {
    private String nome;
    private String[] funcionarios;

    public Empresa() {
        this.nome = "Empresa Desconhecida";
        this.funcionarios = new String[8];
    }

    public Empresa(String nome, String[] funcionarios) {
        this.nome = (nome == null) ? "Empresa Desconhecida" : nome;
        if (funcionarios == null) this.funcionarios = new String[8];
        else this.funcionarios = funcionarios;
    }

    public void imprimirFuncionarios() {
        System.out.println("Empresa: " + nome);
        System.out.println("Funcionarios:");
        for (int i = 0; i < funcionarios.length; i++) {
            String f = funcionarios[i];
            System.out.println((i + 1) + ". " + (f == null ? "<vazio>" : f));
        }
    }

    public int contarFuncionarios() {
        int count = 0;
        for (String f : funcionarios) {
            if (f != null) count++;
        }
        return count;
    }

    public boolean verificarFuncionario(String nomeFunc) {
        if (nomeFunc == null) return false;
        for (String f : funcionarios) {
            if (f != null && f.equalsIgnoreCase(nomeFunc)) return true;
        }
        return false;
    }
}
