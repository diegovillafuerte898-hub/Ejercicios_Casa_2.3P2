import java.util.ArrayList;

public class Repositorio {
    private ArrayList<Commit> commits;

    public Repositorio() {
        this.commits = new ArrayList<>();
    }

    public void registrarCommit(String codigo, String autor, String descripcion) {
        commits.add(new Commit(codigo, autor, descripcion));
    }

    public void eliminarUltimoCommit() {
        if (!commits.isEmpty()) {
            commits.remove(commits.size() - 1);
        }
    }

    public Commit buscarPorCodigo(String codigo) {
        for (Commit c : commits) {
            if (c.getCodigo().equals(codigo)) return c;
        }
        return null;
    }

    public int contarPorAutor(String autor) {
        int count = 0;
        for (Commit c : commits) {
            if (c.getAutor().equalsIgnoreCase(autor)) count++;
        }
        return count;
    }

    public String mostrarHistorial() {
        String res = "";
        for (Commit c : commits) {
            res += c.mostrarInformacion() + "\n";
        }
        return res;
    }
}
