package br.com.baozistore.controller;
import br.com.baozistore.model.*;
import br.com.baozistore.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoRepository pedidos;
    private final ClienteRepository clientes;
    private final ProdutoRepository produtos;
    public PedidoController(PedidoRepository pedidos, ClienteRepository clientes, ProdutoRepository produtos) {
        this.pedidos=pedidos; this.clientes=clientes; this.produtos=produtos;
    }
    public record Entrada(@NotNull @Positive Long clienteId, @NotNull @Positive Long produtoId, @NotNull @Positive Integer quantidade) {}
    public record Saida(Long id, Long clienteId, Long produtoId, Integer quantidade) {}
    private Saida converter(Pedido p) { return new Saida(p.getId(), p.getCliente().getId(), p.getProduto().getId(), p.getQuantidade()); }
    private Pedido localizar(Long id) { return pedidos.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado")); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) @Transactional
    public Saida criar(@Valid @RequestBody Entrada entrada) {
        Cliente cliente=clientes.findById(entrada.clienteId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
        Produto produto=produtos.findById(entrada.produtoId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
        if (!Boolean.TRUE.equals(produto.getEstoque())) throw new ResponseStatusException(HttpStatus.CONFLICT, "Produto indisponível");
        Pedido p=new Pedido(); p.setCliente(cliente); p.setProduto(produto); p.setQuantidade(entrada.quantidade());
        return converter(pedidos.save(p));
    }
    @GetMapping @Transactional(readOnly=true)
    public List<Saida> listar() { return pedidos.findAll().stream().map(this::converter).toList(); }
    @GetMapping("/{id}") @Transactional(readOnly=true)
    public Saida consultar(@PathVariable Long id) { return converter(localizar(id)); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) { pedidos.delete(localizar(id)); }
}
