public class Turma {
    private String nomeTurma;
    private String[] alunos;

    public Turma() {
        this.nomeTurma = "Sem Nome";
        this.alunos = new String[5];
    }

    public Turma(String nomeTurma, String[] alunos) {
        this.nomeTurma = (nomeTurma == null) ? "Sem Nome" : nomeTurma;
        if (alunos == null) {
            this.alunos = new String[5];
        } else {
            this.alunos = alunos;
        }
    }

    public void imprimirTurma() {
        System.out.println("Turma: " + nomeTurma);
        System.out.println("Alunos:");
        for (int i = 0; i < alunos.length; i++) {
            String a = alunos[i];
            System.out.println((i + 1) + ". " + (a == null ? "<vazio>" : a));
        }
    }

    public int quantidadeAlunos() {
        int count = 0;
        for (String a : alunos) {
            if (a != null) count++;
        }
        return count;
    }

    public boolean buscarAluno(String nome) {
        if (nome == null) return false;
        for (String a : alunos) {
            if (a != null && a.equalsIgnoreCase(nome)) return true;
        }
        return false;
    }
}
