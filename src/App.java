import model.*;
import service.*;

public class  App {
    public static void main(String[] args) {
        LivroService livroService = new LivroService();
        PedidoService pedidoService = new PedidoService();

        Livro livro1 = new Livro("Java Básico", "Ana Souza", 59.90);
        Livro livro2 = new Livro("SOLID para Iniciantes", "Carlos Lima", 89.90);
        livroService.cadastrarLivro(livro1);
        livroService.cadastrarLivro(livro2);

        Cliente cliente = new Cliente("João Pedro", "joao@email.com");
        Pedido pedido = pedidoService.criarPedido(cliente);
        pedidoService.adicionarLivroAoPedido(pedido, livro1);
        pedidoService.adicionarLivroAoPedido(pedido, livro2);

        System.out.println(pedido);
    }
}
