package br.com.baozi.controller;
import br.com.baozi.model.Cliente;
import br.com.baozi.repository.*;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/clientes")
public class ClienteController {
 private final ClienteRepository repo; private final PedidoRepository pedidos;
 public ClienteController(ClienteRepository repo, PedidoRepository pedidos){this.repo=repo; this.pedidos=pedidos;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Cliente criar(@Valid @RequestBody Cliente item){  return repo.save(item); }
 @GetMapping public List<Cliente> listar(){return repo.findAll();}
 @GetMapping("/{id}") public Cliente buscar(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){buscar(id); if(pedidos.existsByClienteId(id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Existem pedidos vinculados"); repo.deleteById(id);}
}
