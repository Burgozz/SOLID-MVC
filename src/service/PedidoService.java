package service;

import model.Cliente;
import model.Livro;
import model.Pedido;

public class PedidoService {
    public Pedido criarPedido(Cliente cliente) {
        return new Pedido(cliente);
    }

    public void adicionarLivroAoPedido(Pedido pedido, Livro livro) {
        pedido.adicionarLivro(livro);
    }
    public double finalizarPedido(Pedido pedido) {
        return pedido.calcularTotal();
    }
}
