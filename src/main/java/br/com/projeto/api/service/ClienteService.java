package br.com.projeto.api.service;

import org.springframework.stereotype.Service;

import br.com.projeto.api.modelo.Cliente;
import br.com.projeto.api.repositorio.Repositorio;

@Service
public class ClienteService {

    private final Repositorio repositorio;

    // Injeção por construtor
    public ClienteService(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    // Centraliza a regra de cadastro de cliente.
    public Cliente cadastrar(Cliente cliente) {
        return repositorio.save(cliente);
    }

    // Retorna todos os clientes cadastrados.
    public Iterable<Cliente> listar() {
        return repositorio.findAll();
    }

    // Atualiza os dados de um cliente existente.
    public Cliente editar(Cliente cliente) {
        return repositorio.save(cliente);
    }

    // Remove um cliente pelo código.
    public void remover(Long codigo) {
        repositorio.deleteById(codigo);
    }
}
