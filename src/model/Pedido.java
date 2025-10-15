package model;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Cliente cliente;
    private List<Livro> livros = new ArrayList<>();
    public Pedido (Cliente cliente) {
        this.cliente = cliente;
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }
    public double calcularTotal() {
        return livros.stream().mapToDouble(Livro::getPreco).sum();
    }

    @Override
    public String toString() {
        return "Pedido de " + cliente.getNome() + " - Total: R$ " + calcularTotal();
    }
}
