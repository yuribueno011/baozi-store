package br.com.baozi.controller;
import br.com.baozi.model.Pedido;
import br.com.baozi.repository.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/pedidos")
public class PedidoController {
 private final PedidoRepository repo; private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository repo, ClienteRepository clientes, ProdutoRepository produtos){this.repo=repo; this.clientes=clientes; this.produtos=produtos;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Pedido criar(@Valid @RequestBody Pedido item){ if (!clientes.existsById(item.getClienteId()) || !produtos.existsById(item.getProdutoId())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Cliente ou produto inexistente"); return repo.save(item); }
 @GetMapping public List<Pedido> listar(){return repo.findAll();}
 @GetMapping("/{id}") public Pedido buscar(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){buscar(id);  repo.deleteById(id);}
}
