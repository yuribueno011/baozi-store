package br.com.baozi.controller;
import br.com.baozi.model.Produto;
import br.com.baozi.repository.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/produtos")
public class ProdutoController {
 private final ProdutoRepository repo; private final PedidoRepository pedidos;
 public ProdutoController(ProdutoRepository repo, PedidoRepository pedidos){this.repo=repo; this.pedidos=pedidos;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Produto criar(@Valid @RequestBody Produto item){  return repo.save(item); }
 @GetMapping public List<Produto> listar(){return repo.findAll();}
 @GetMapping("/{id}") public Produto buscar(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){buscar(id); if(pedidos.existsByProdutoId(id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Existem pedidos vinculados"); repo.deleteById(id);}
}
