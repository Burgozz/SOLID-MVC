package repository;

import java.util.ArrayList;
import java.util.List;

public class RepositorioGenerico<T> {
    private List<T> dados = new ArrayList<>();

    public void salvar(T obj) {
        dados.add(obj);
    }

    public List<T> listarTodos() {
        return dados;
    }
}
