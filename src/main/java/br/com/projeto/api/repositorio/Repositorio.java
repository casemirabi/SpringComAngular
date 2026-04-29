package br.com.projeto.api.repositorio;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.com.projeto.api.modelo.Cliente;

@Repository //  O projeto entende que esse arquivo é um repositorio
public interface Repositorio extends CrudRepository<Cliente, Long> {

}
