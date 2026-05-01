package br.com.projeto.api.controle;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.projeto.api.modelo.Cliente;
import br.com.projeto.api.service.ClienteService;


@RestController
@CrossOrigin(origins="*")
public class Controle {


    private final ClienteService clienteService;

    // O controller depende do service, não mais diretamente do repository.
    public Controle(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente cadastrar(@RequestBody Cliente cliente) {
        return clienteService.cadastrar(cliente);
    }

    // Metódo que retorna a lista de clientes
    @GetMapping("/")
    public Iterable<Cliente> selecionar() {
        return clienteService.listar();
    }

    @PutMapping
    public Cliente editar(@RequestBody Cliente cliente){
        return clienteService.editar(cliente);
    }

    @DeleteMapping("/{codigo}")
    public void remover(@PathVariable long codigo){
        clienteService.remover(codigo);

    }

}
